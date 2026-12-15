
package backend;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.Serializable;

public class Persistencia {

    // Guardar o sistema e os contadores num ficheiro
    public static void guardarSistema(Sistema sistema, String caminho)
            throws IOException {

        DadosPersistencia dados = new DadosPersistencia(sistema);

        try (ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(caminho))) {

            out.writeObject(dados);
        }
    }

    // Carregar o sistema e restaurar os contadores
    public static Sistema carregarSistema(String caminho)
            throws IOException, ClassNotFoundException {

        DadosPersistencia dados;

        try (ObjectInputStream in =
                new ObjectInputStream(new FileInputStream(caminho))) {

            dados = (DadosPersistencia) in.readObject();
        }

        // Restaurar os contadores
        Colonia.setTotalId(dados.getTotalIdColonia());
        Habitante.setTotalIdHabitante(dados.getTotalIdHabitante());
        GestorColonia.setTotalIdGestor(dados.getTotalIdGestor());
        AdminColonia.setTotalIdAdmin(dados.getTotalIdAdmin());
        Missao.setTotalIdMissao(dados.getTotalIdMissao());
        Descoberta.setTotalIdDescoberta(dados.getTotalIdDescoberta());

        return dados.getSistema();
    }
}

// Classe auxiliar para guardar os dados
class DadosPersistencia implements Serializable {

    private static final long serialVersionUID = 1L;

    private Sistema sistema;

    private int totalIdColonia;
    private int totalIdHabitante;
    private int totalIdGestor;
    private int totalIdAdmin;
    private int totalIdMissao;
    private int totalIdDescoberta;

    public DadosPersistencia(Sistema sistema) {

        this.sistema = sistema;

        // Guardar o valor atual de cada contador
        this.totalIdColonia = Colonia.getTotalId();
        this.totalIdHabitante = Habitante.getTotalIdHabitante();
        this.totalIdGestor = GestorColonia.getTotalIdGestor();
        this.totalIdAdmin = AdminColonia.getTotalIdAdmin();
        this.totalIdMissao = Missao.getTotalIdMissao();
        this.totalIdDescoberta = Descoberta.getTotalIdDescoberta();
    }

    public Sistema getSistema() {
        return sistema;
    }

    public int getTotalIdColonia() {
        return totalIdColonia;
    }

    public int getTotalIdHabitante() {
        return totalIdHabitante;
    }

    public int getTotalIdGestor() {
        return totalIdGestor;
    }

    public int getTotalIdAdmin() {
        return totalIdAdmin;
    }

    public int getTotalIdMissao() {
        return totalIdMissao;
    }

    public int getTotalIdDescoberta() {
        return totalIdDescoberta;
    }
}
