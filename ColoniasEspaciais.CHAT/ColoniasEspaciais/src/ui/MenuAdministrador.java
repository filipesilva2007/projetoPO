package ui;

import java.util.Arrays;

import negocio.Administrador;
import negocio.Colonia;
import negocio.EstadoMissao;
import negocio.GestorColonia;
import negocio.Habitante;
import negocio.Missao;
import negocio.NegocioException;
import negocio.Persistencia;
import negocio.SistemaColonias;
import negocio.TipoHabitante;

/** Funcionalidades do perfil Administrador. */
class MenuAdministrador extends Menu {
    private final Administrador administrador;

    MenuAdministrador(Consola consola, SistemaColonias sistema, Persistencia persistencia,
                      Administrador administrador) {
        super(consola, sistema, persistencia);
        this.administrador = administrador;
    }

    @Override
    protected String titulo() {
        return "ÁREA DO ADMINISTRADOR - " + administrador.getNome();
    }

    @Override
    protected String[] opcoes() {
        return new String[] {
            "Listar colónias",
            "Criar colónia",
            "Editar colónia",
            "Remover colónia",
            "Listar habitantes",
            "Adicionar habitante",
            "Remover habitante",
            "Listar gestores",
            "Adicionar gestor",
            "Remover gestor",
            "Monitorizar missões",
            "Estatísticas globais e por colónia",
            "Alterar password"
        };
    }

    @Override
    protected void tratar(int opcao) throws NegocioException {
        switch (opcao) {
            case 1:
                listarColonias();
                break;
            case 2:
                criarColonia();
                break;
            case 3:
                editarColonia();
                break;
            case 4:
                removerColonia();
                break;
            case 5:
                listarHabitantes();
                break;
            case 6:
                adicionarHabitante();
                break;
            case 7:
                removerHabitante();
                break;
            case 8:
                listarGestores();
                break;
            case 9:
                adicionarGestor();
                break;
            case 10:
                removerGestor();
                break;
            case 11:
                monitorizarMissoes();
                break;
            case 12:
                estatisticas();
                break;
            default:
                alterarPassword(administrador);
                break;
        }
    }

    // ---------------------------------------------------------------- colonias

    private void listarColonias() {
        if (sistema.getColonias().isEmpty()) {
            consola.aviso("Não existem colónias registadas.");
        }
        for (Colonia c : sistema.getColonias()) {
            consola.escreverLinha(Apresentacao.resumoColonia(c));
        }
    }

    private void criarColonia() throws NegocioException {
        String nome = consola.lerTexto("Nome da colónia: ");
        String planeta = consola.lerTexto("Planeta: ");
        Colonia c = sistema.criarColonia(nome, planeta);
        consola.sucesso("Colónia #" + c.getId() + " criada.");
    }

    private void editarColonia() throws NegocioException {
        Colonia c = escolher("Colónias:", sistema.getColonias(), Apresentacao::resumoColonia);
        if (c == null) {
            return;
        }
        consola.escreverLinha("Prima Enter para manter o valor atual.");
        String nome = consola.lerTextoOuManter("Nome", c.getNome());
        String planeta = consola.lerTextoOuManter("Planeta", c.getPlaneta());
        sistema.editarColonia(c, nome, planeta);
        consola.sucesso("Colónia atualizada.");
    }

    private void removerColonia() throws NegocioException {
        Colonia c = escolher("Colónias:", sistema.getColonias(), Apresentacao::resumoColonia);
        if (c != null && consola.confirmar("Remover a colónia '" + c.getNome() + "'?")) {
            sistema.removerColonia(c);
            consola.sucesso("Colónia removida.");
        }
    }

    // ---------------------------------------------------------------- habitantes

    private void listarHabitantes() {
        if (sistema.getHabitantes().isEmpty()) {
            consola.aviso("Não existem habitantes registados.");
        }
        for (Habitante h : sistema.getHabitantes()) {
            consola.escreverLinha(Apresentacao.resumoHabitante(h));
        }
    }

    private void adicionarHabitante() throws NegocioException {
        Colonia colonia = escolher("Colónia do habitante:", sistema.getColonias(), Apresentacao::resumoColonia);
        if (colonia == null) {
            return;
        }
        TipoHabitante tipo = escolher("Tipo de habitante:", Arrays.asList(TipoHabitante.values()),
                TipoHabitante::getDescricao);
        if (tipo == null) {
            return;
        }
        String nome = consola.lerTexto("Nome completo: ");
        String email = consola.lerTexto("Email institucional: ");
        String profissao = consola.lerTexto("Profissão: ");
        String caracteristica = null;
        if (tipo.temCaracteristica()) {
            caracteristica = consola.lerTexto(tipo.getRotuloCaracteristica() + ": ");
        }
        String password = consola.lerTexto("Password inicial (mín. 6 caracteres): ");
        Habitante h = sistema.criarHabitante(tipo, nome, email, password, profissao, colonia, caracteristica);
        consola.sucesso("Habitante #" + h.getId() + " (" + tipo.getDescricao() + ") criado.");
    }

    private void removerHabitante() throws NegocioException {
        Habitante h = escolher("Habitantes:", sistema.getHabitantes(), Apresentacao::resumoHabitante);
        if (h != null && consola.confirmar("Remover " + h.getNome() + "?")) {
            sistema.removerHabitante(h);
            consola.sucesso("Habitante removido.");
        }
    }

    // ---------------------------------------------------------------- gestores

    private void listarGestores() {
        if (sistema.getGestores().isEmpty()) {
            consola.aviso("Não existem gestores registados.");
        }
        for (GestorColonia g : sistema.getGestores()) {
            consola.escreverLinha(Apresentacao.resumoGestor(g));
        }
    }

    private void adicionarGestor() throws NegocioException {
        Colonia colonia = escolher("Colónia a gerir:", sistema.getColonias(), Apresentacao::resumoColonia);
        if (colonia == null) {
            return;
        }
        String nome = consola.lerTexto("Nome completo: ");
        String email = consola.lerTexto("Email: ");
        String password = consola.lerTexto("Password inicial (mín. 6 caracteres): ");
        GestorColonia g = sistema.criarGestor(nome, email, password, colonia);
        consola.sucesso("Gestor #" + g.getId() + " criado.");
    }

    private void removerGestor() throws NegocioException {
        GestorColonia g = escolher("Gestores:", sistema.getGestores(), Apresentacao::resumoGestor);
        if (g != null && consola.confirmar("Remover " + g.getNome() + "?")) {
            sistema.removerGestor(g);
            consola.sucesso("Gestor removido.");
        }
    }

    // ---------------------------------------------------------------- monitorizacao

    private void monitorizarMissoes() {
        if (sistema.getMissoes().isEmpty()) {
            consola.aviso("Não existem missões registadas.");
            return;
        }
        for (EstadoMissao estado : EstadoMissao.values()) {
            consola.linhaVazia();
            consola.escreverLinha("--- " + estado.getDescricao() + " (" + sistema.contarMissoes(estado) + ") ---");
            for (Missao m : sistema.getMissoes()) {
                if (m.getEstado() == estado) {
                    consola.escreverLinha("  " + Apresentacao.resumoMissaoComColonia(m));
                }
            }
        }
        Missao m = escolher("\nVer detalhe de uma missão?", sistema.getMissoes(), Apresentacao::resumoMissaoComColonia);
        if (m != null) {
            Apresentacao.detalheMissao(consola, m);
        }
    }

    private void estatisticas() {
        consola.linhaVazia();
        consola.escreverLinha("ESTATÍSTICAS GLOBAIS");
        consola.escreverLinha("  Colónias    : " + sistema.getColonias().size());
        consola.escreverLinha("  Habitantes  : " + sistema.getHabitantes().size());
        consola.escreverLinha("  Gestores    : " + sistema.getGestores().size());
        consola.escreverLinha("  Missões     : " + sistema.getMissoes().size() + " (planeadas: "
                + sistema.contarMissoes(EstadoMissao.PLANEADA) + ", em curso: "
                + sistema.contarMissoes(EstadoMissao.EM_CURSO) + ", concluídas: "
                + sistema.contarMissoes(EstadoMissao.CONCLUIDA) + ")");
        consola.escreverLinha("  Descobertas : " + sistema.getDescobertas().size());
        consola.linhaVazia();
        consola.escreverLinha("POR COLÓNIA");
        for (Colonia c : sistema.getColonias()) {
            consola.escreverLinha(String.format("  %s (%s): %d habitantes, %d gestores, missões: %d planeadas / %d em curso / %d concluídas",
                    c.getNome(), c.getPlaneta(), c.getHabitantes().size(), c.getGestores().size(),
                    c.getNumeroMissoes(EstadoMissao.PLANEADA), c.getNumeroMissoes(EstadoMissao.EM_CURSO),
                    c.getNumeroMissoesConcluidas()));
        }
    }
}
