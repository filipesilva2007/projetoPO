package ui;

import java.util.List;
import java.util.function.Function;

import negocio.NegocioException;
import negocio.Persistencia;
import negocio.PersistenciaException;
import negocio.SistemaColonias;

/**
 * Esqueleto comum a todos os menus (padrao Template Method): mostra as opcoes, le a escolha,
 * trata os erros de negocio e grava os dados depois de cada operacao.
 * Cada perfil (habitante, gestor, administrador) so define o titulo, as opcoes e o que fazer.
 */
abstract class Menu {
    protected final Consola consola;
    protected final SistemaColonias sistema;
    private final Persistencia persistencia;

    protected Menu(Consola consola, SistemaColonias sistema, Persistencia persistencia) {
        this.consola = consola;
        this.sistema = sistema;
        this.persistencia = persistencia;
    }

    protected abstract String titulo();

    /** Textos das opcoes 1..n (a opcao 0 e sempre "Terminar sessao"). */
    protected abstract String[] opcoes();

    protected abstract void tratar(int opcao) throws NegocioException;

    /** Corre o menu ate o utilizador terminar a sessao. */
    final void executar() {
        while (true) {
            consola.titulo(titulo());
            String[] opcoes = opcoes();
            for (int i = 0; i < opcoes.length; i++) {
                consola.escreverLinha(String.format("%3d. %s", i + 1, opcoes[i]));
            }
            consola.escreverLinha("  0. Terminar sessão");
            int opcao = consola.lerInteiro("Opção: ", 0, opcoes.length);
            if (opcao == 0) {
                return;
            }
            try {
                tratar(opcao);
            } catch (NegocioException e) {
                consola.erro(e.getMessage());
            }
            guardar();
        }
    }

    private void guardar() {
        try {
            persistencia.guardar(sistema);
        } catch (PersistenciaException e) {
            consola.erro("Os dados não foram gravados: " + e.getMessage());
        }
    }

    /** Mostra uma lista numerada e devolve o item escolhido (null se nao houver itens ou se cancelar). */
    protected <T> T escolher(String cabecalho, List<T> itens, Function<T, String> descricao) {
        if (itens.isEmpty()) {
            consola.aviso("Não há itens disponíveis para esta operação.");
            return null;
        }
        consola.escreverLinha(cabecalho);
        for (int i = 0; i < itens.size(); i++) {
            consola.escreverLinha(String.format("%3d. %s", i + 1, descricao.apply(itens.get(i))));
        }
        int escolha = consola.lerInteiro("Escolha (0 para cancelar): ", 0, itens.size());
        return escolha == 0 ? null : itens.get(escolha - 1);
    }

    protected void alterarPassword(negocio.Utilizador utilizador) throws NegocioException {
        String atual = consola.lerTexto("Password atual: ");
        String nova = consola.lerTexto("Nova password: ");
        String confirmacao = consola.lerTexto("Repita a nova password: ");
        if (!nova.equals(confirmacao)) {
            consola.erro("As passwords não coincidem.");
            return;
        }
        sistema.alterarPassword(utilizador, atual, nova);
        consola.sucesso("Password alterada.");
    }
}
