package ui;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import negocio.Descoberta;
import negocio.EstadoMissao;
import negocio.GestorColonia;
import negocio.Habitante;
import negocio.Missao;
import negocio.NegocioException;
import negocio.Persistencia;
import negocio.SistemaColonias;
import negocio.TipoDescoberta;

/** Funcionalidades do perfil Gestor de Colonia. */
class MenuGestor extends Menu {
    private final GestorColonia gestor;

    MenuGestor(Consola consola, SistemaColonias sistema, Persistencia persistencia,
               GestorColonia gestor) {
        super(consola, sistema, persistencia);
        this.gestor = gestor;
    }

    @Override
    protected String titulo() {
        return "ÁREA DO GESTOR - " + gestor.getNome() + " (" + gestor.getColonia().getNome() + ")";
    }

    @Override
    protected String[] opcoes() {
        return new String[] {
            "Acompanhar progresso das minhas missões",
            "Ver detalhe de uma missão (equipa e descobertas)",
            "Criar missão",
            "Adicionar participante a uma missão",
            "Remover participante de uma missão",
            "Avançar estado de uma missão (iniciar / concluir)",
            "Registar descoberta",
            "Remover missão planeada",
            "Alterar password"
        };
    }

    @Override
    protected void tratar(int opcao) throws NegocioException {
        switch (opcao) {
            case 1:
                acompanharMissoes();
                break;
            case 2:
                detalheMissao();
                break;
            case 3:
                criarMissao();
                break;
            case 4:
                adicionarParticipante();
                break;
            case 5:
                removerParticipante();
                break;
            case 6:
                avancarEstado();
                break;
            case 7:
                registarDescoberta();
                break;
            case 8:
                removerMissao();
                break;
            default:
                alterarPassword(gestor);
                break;
        }
    }

    private void acompanharMissoes() {
        List<Missao> missoes = gestor.getMissoes();
        consola.escreverLinha("Missões supervisionadas: " + gestor.getNumeroMissoesSupervisionadas()
                + " (" + gestor.getNumeroMissoesAtivas() + " ativas)");
        if (missoes.isEmpty()) {
            consola.aviso("Ainda não criou nenhuma missão.");
            return;
        }
        for (EstadoMissao estado : EstadoMissao.values()) {
            consola.linhaVazia();
            consola.escreverLinha("--- " + estado.getDescricao() + " ---");
            boolean alguma = false;
            for (Missao m : missoes) {
                if (m.getEstado() == estado) {
                    consola.escreverLinha("  " + Apresentacao.resumoMissao(m));
                    alguma = true;
                }
            }
            if (!alguma) {
                consola.escreverLinha("  (nenhuma)");
            }
        }
    }

    private void detalheMissao() {
        Missao m = escolher("Missões:", gestor.getMissoes(), Apresentacao::resumoMissao);
        if (m != null) {
            Apresentacao.detalheMissao(consola, m);
        }
    }

    private void criarMissao() throws NegocioException {
        String designacao = consola.lerTexto("Designação da missão: ");
        String objetivo = consola.lerTexto("Objetivo: ");
        Missao m = sistema.criarMissao(gestor, designacao, objetivo);
        consola.sucesso("Missão #" + m.getId() + " criada (planeada). Adicione participantes antes de a iniciar.");
    }

    /** Missoes que ainda aceitam alteracoes na equipa. */
    private List<Missao> missoesAbertas() {
        List<Missao> abertas = new ArrayList<>();
        for (Missao m : gestor.getMissoes()) {
            if (m.getEstado() != EstadoMissao.CONCLUIDA) {
                abertas.add(m);
            }
        }
        return abertas;
    }

    private void adicionarParticipante() throws NegocioException {
        Missao m = escolher("Missão a que adicionar:", missoesAbertas(), Apresentacao::resumoMissao);
        if (m == null) {
            return;
        }
        List<Habitante> candidatos = new ArrayList<>();
        for (Habitante h : gestor.getColonia().getHabitantes()) {
            if (!m.temParticipante(h)) {
                candidatos.add(h);
            }
        }
        Habitante h = escolher("Habitantes disponíveis:", candidatos, Apresentacao::resumoHabitante);
        if (h != null) {
            sistema.adicionarParticipante(gestor, m, h);
            consola.sucesso(h.getNome() + " adicionado à missão '" + m.getDesignacao() + "'.");
        }
    }

    private void removerParticipante() throws NegocioException {
        Missao m = escolher("Missão de que remover:", missoesAbertas(), Apresentacao::resumoMissao);
        if (m == null) {
            return;
        }
        Habitante h = escolher("Equipa:", m.getEquipa(), Apresentacao::resumoHabitante);
        if (h != null) {
            sistema.removerParticipante(gestor, m, h);
            consola.sucesso(h.getNome() + " removido da missão '" + m.getDesignacao() + "'.");
        }
    }

    private void avancarEstado() throws NegocioException {
        Missao m = escolher("Missão:", missoesAbertas(), Apresentacao::resumoMissao);
        if (m == null) {
            return;
        }
        String acao = m.getEstado() == EstadoMissao.PLANEADA ? "iniciar" : "concluir";
        if (consola.confirmar("Deseja " + acao + " a missão '" + m.getDesignacao() + "'?")) {
            sistema.avancarEstado(gestor, m);
            consola.sucesso("Estado da missão: " + m.getEstado().getDescricao() + ".");
        }
    }

    private void registarDescoberta() throws NegocioException {
        List<Missao> emCurso = new ArrayList<>();
        for (Missao m : gestor.getMissoes()) {
            if (m.getEstado() == EstadoMissao.EM_CURSO) {
                emCurso.add(m);
            }
        }
        Missao m = escolher("Missão em curso:", emCurso, Apresentacao::resumoMissao);
        if (m == null) {
            return;
        }
        Habitante h = escolher("Habitante responsável:", m.getEquipa(), Apresentacao::resumoHabitante);
        if (h == null) {
            return;
        }
        TipoDescoberta tipo = escolher("Tipo de descoberta:",
                java.util.Arrays.asList(TipoDescoberta.values()), TipoDescoberta::getDescricao);
        if (tipo == null) {
            return;
        }
        LocalDate data = consola.lerDataOuHoje("Data da descoberta");
        String descricao = consola.lerTexto("Descrição: ");
        Descoberta d = sistema.registarDescoberta(gestor, m, h, tipo, data, descricao);
        consola.sucesso("Descoberta #" + d.getId() + " registada.");
    }

    private void removerMissao() throws NegocioException {
        List<Missao> planeadas = new ArrayList<>();
        for (Missao m : gestor.getMissoes()) {
            if (m.getEstado() == EstadoMissao.PLANEADA) {
                planeadas.add(m);
            }
        }
        Missao m = escolher("Missões planeadas:", planeadas, Apresentacao::resumoMissao);
        if (m != null && consola.confirmar("Remover definitivamente a missão '" + m.getDesignacao() + "'?")) {
            sistema.removerMissao(gestor, m);
            consola.sucesso("Missão removida.");
        }
    }
}
