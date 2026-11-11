package ui;

import negocio.Administrador;
import negocio.AutenticacaoException;
import negocio.GestorColonia;
import negocio.Habitante;
import negocio.Persistencia;
import negocio.PersistenciaException;
import negocio.SistemaColonias;
import negocio.Utilizador;

/** Ponto de entrada da interface: carrega os dados, autentica e entrega ao menu do perfil. */
public class Aplicacao {
    private static final int MAX_TENTATIVAS = 3;

    private final Consola consola;
    private final Persistencia persistencia;
    private SistemaColonias sistema;

    public Aplicacao(Consola consola, Persistencia persistencia) {
        this.consola = consola;
        this.persistencia = persistencia;
    }

    public void executar() {
        try {
            sistema = carregarSistema();
            if (sistema == null) {
                return;
            }
            while (menuInicial()) {
                // repete ate o utilizador escolher sair
            }
        } catch (EntradaTerminadaException e) {
            consola.linhaVazia();
            consola.aviso("Entrada de dados terminada.");
        } finally {
            guardarFinal();
        }
        consola.escreverLinha("Até à próxima!");
    }

    private SistemaColonias carregarSistema() {
        try {
            return persistencia.carregar();
        } catch (PersistenciaException e) {
            consola.erro(e.getMessage());
            consola.aviso("O ficheiro pode estar danificado ou ser de uma versão incompatível.");
            if (consola.confirmar("Arquivar o ficheiro e começar com um sistema novo?")) {
                try {
                    consola.sucesso("Ficheiro guardado como " + persistencia.arquivarFicheiroDanificado());
                    return new SistemaColonias();
                } catch (PersistenciaException e2) {
                    consola.erro(e2.getMessage());
                }
            }
            return null;
        }
    }

    private void guardarFinal() {
        if (sistema == null) {
            return;
        }
        try {
            persistencia.guardar(sistema);
        } catch (PersistenciaException e) {
            consola.erro(e.getMessage());
        }
    }

    /** Devolve false quando o utilizador escolhe sair da aplicacao. */
    private boolean menuInicial() {
        consola.titulo("COLÓNIAS ESPACIAIS - GESTÃO DE MISSÕES");
        consola.escreverLinha("  1. Autenticar");
        consola.escreverLinha("  0. Sair");
        if (contaInicialAindaAtiva()) {
            consola.aviso("Primeira utilização? Conta de administrador: "
                    + SistemaColonias.ADMIN_EMAIL_INICIAL + " / " + SistemaColonias.ADMIN_PASSWORD_INICIAL);
        }
        if (consola.lerInteiro("Opção: ", 0, 1) == 0) {
            return false;
        }
        Utilizador utilizador = autenticar();
        if (utilizador != null) {
            consola.sucesso("Bem-vindo(a), " + utilizador.getNome() + " [" + utilizador.getPerfil() + "].");
            criarMenu(utilizador).executar();
        }
        return true;
    }

    private boolean contaInicialAindaAtiva() {
        for (Administrador a : sistema.getAdministradores()) {
            if (a.getEmail().equals(SistemaColonias.ADMIN_EMAIL_INICIAL)
                    && a.verificarPassword(SistemaColonias.ADMIN_PASSWORD_INICIAL)) {
                return true;
            }
        }
        return false;
    }

    private Utilizador autenticar() {
        for (int tentativa = 1; tentativa <= MAX_TENTATIVAS; tentativa++) {
            String email = consola.lerTexto("Email: ");
            String password = consola.lerTexto("Password: ");
            try {
                return sistema.autenticar(email, password);
            } catch (AutenticacaoException e) {
                consola.erro(e.getMessage() + " (tentativa " + tentativa + " de " + MAX_TENTATIVAS + ")");
            }
        }
        return null;
    }

    private Menu criarMenu(Utilizador u) {
        if (u instanceof Administrador) {
            return new MenuAdministrador(consola, sistema, persistencia, (Administrador) u);
        }
        if (u instanceof GestorColonia) {
            return new MenuGestor(consola, sistema, persistencia, (GestorColonia) u);
        }
        return new MenuHabitante(consola, sistema, persistencia, (Habitante) u);
    }
}
