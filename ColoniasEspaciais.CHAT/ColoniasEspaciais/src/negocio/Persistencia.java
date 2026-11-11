package negocio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Grava e recupera o estado do sistema num ficheiro (serializacao de objetos).
 * A gravacao e feita para um ficheiro temporario que depois substitui o original,
 * por isso uma falha a meio da escrita nunca estraga os dados anteriores.
 */
public class Persistencia {
    private final Path ficheiro;

    public Persistencia(Path ficheiro) {
        this.ficheiro = ficheiro;
    }

    public Path getFicheiro() {
        return ficheiro;
    }

    public boolean existe() {
        return Files.exists(ficheiro);
    }

    /** Le o sistema do ficheiro; se o ficheiro nao existir, devolve um sistema novo. */
    public SistemaColonias carregar() throws PersistenciaException {
        if (!existe()) {
            return new SistemaColonias();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(ficheiro))) {
            return (SistemaColonias) in.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new PersistenciaException(
                    "Não foi possível ler o ficheiro de dados '" + ficheiro + "'.", e);
        }
    }

    public void guardar(SistemaColonias sistema) throws PersistenciaException {
        Path temporario = ficheiro.resolveSibling(ficheiro.getFileName() + ".tmp");
        try {
            Path pasta = ficheiro.toAbsolutePath().getParent();
            if (pasta != null) {
                Files.createDirectories(pasta);
            }
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temporario))) {
                out.writeObject(sistema);
            }
            try {
                Files.move(temporario, ficheiro,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporario, ficheiro, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível gravar os dados em '" + ficheiro + "'.", e);
        }
    }

    /** Renomeia um ficheiro ilegivel (para nao ser perdido) e devolve o novo caminho. */
    public Path arquivarFicheiroDanificado() throws PersistenciaException {
        Path destino = ficheiro.resolveSibling(ficheiro.getFileName() + ".danificado-" + System.currentTimeMillis());
        try {
            return Files.move(ficheiro, destino);
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível arquivar o ficheiro danificado.", e);
        }
    }
}
