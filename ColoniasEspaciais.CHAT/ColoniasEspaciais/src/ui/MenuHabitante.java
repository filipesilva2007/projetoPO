package ui;

import java.util.List;

import negocio.Descoberta;
import negocio.EstadoMissao;
import negocio.Habitante;
import negocio.Missao;
import negocio.NegocioException;
import negocio.Persistencia;
import negocio.SistemaColonias;

/** Funcionalidades do perfil Habitante. */
class MenuHabitante extends Menu {
    private final Habitante habitante;

    MenuHabitante(Consola consola, SistemaColonias sistema, Persistencia persistencia,
                  Habitante habitante) {
        super(consola, sistema, persistencia);
        this.habitante = habitante;
    }

    @Override
    protected String titulo() {
        return "ÁREA DO HABITANTE - " + habitante.getNome();
    }

    @Override
    protected String[] opcoes() {
        return new String[] {
            "Ver os meus dados pessoais",
            "Editar os meus dados pessoais",
            "Alterar password",
            "Ver as missões em que participo",
            "Consultar as minhas estatísticas"
        };
    }

    @Override
    protected void tratar(int opcao) throws NegocioException {
        switch (opcao) {
            case 1:
                Apresentacao.dadosHabitante(consola, habitante);
                break;
            case 2:
                editarDados();
                break;
            case 3:
                alterarPassword(habitante);
                break;
            case 4:
                verMissoes();
                break;
            default:
                verEstatisticas();
                break;
        }
    }

    private void editarDados() throws NegocioException {
        consola.escreverLinha("Prima Enter para manter o valor atual.");
        String nome = consola.lerTextoOuManter("Nome completo", habitante.getNome());
        String email = consola.lerTextoOuManter("Email institucional", habitante.getEmail());
        String profissao = consola.lerTextoOuManter("Profissão", habitante.getProfissao());
        sistema.alterarDadosHabitante(habitante, nome, email, profissao);
        consola.sucesso("Dados atualizados.");
    }

    private void verMissoes() {
        List<Missao> missoes = habitante.getMissoes();
        if (missoes.isEmpty()) {
            consola.aviso("Ainda não participa em nenhuma missão.");
            return;
        }
        for (Missao m : missoes) {
            consola.linhaVazia();
            consola.escreverLinha(Apresentacao.resumoMissao(m));
            consola.escreverLinha("    Objetivo: " + m.getObjetivo());
            consola.escreverLinha("    Gestor  : " + m.getGestor().getNome());
            List<Descoberta> minhas = m.getDescobertasDe(habitante);
            consola.escreverLinha("    As minhas descobertas nesta missão: " + minhas.size());
            for (Descoberta d : minhas) {
                consola.escreverLinha("      - " + Apresentacao.descoberta(d));
            }
        }
    }

    private void verEstatisticas() {
        int planeadas = 0;
        int emCurso = 0;
        for (Missao m : habitante.getMissoes()) {
            if (m.getEstado() == EstadoMissao.PLANEADA) {
                planeadas++;
            } else if (m.getEstado() == EstadoMissao.EM_CURSO) {
                emCurso++;
            }
        }
        consola.linhaVazia();
        consola.escreverLinha("Estatísticas de " + habitante.getNome());
        consola.escreverLinha("  Missões realizadas (concluídas): " + habitante.getNumeroMissoesRealizadas());
        consola.escreverLinha("  Missões em curso               : " + emCurso);
        consola.escreverLinha("  Missões planeadas              : " + planeadas);
        consola.escreverLinha("  Total de missões               : " + habitante.getNumeroMissoesParticipadas());
        consola.escreverLinha("  Descobertas registadas         : " + habitante.getNumeroDescobertas());
    }
}
