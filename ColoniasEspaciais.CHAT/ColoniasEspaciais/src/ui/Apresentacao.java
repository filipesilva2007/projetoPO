package ui;

import java.time.format.DateTimeFormatter;
import java.util.List;

import negocio.Colonia;
import negocio.Descoberta;
import negocio.GestorColonia;
import negocio.Habitante;
import negocio.Missao;

/** Funcoes de formatacao do texto mostrado ao utilizador (sem logica de negocio). */
final class Apresentacao {
    static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Apresentacao() {
    }

    /** Barra de progresso simples baseada no estado: [#--] [##-] [###]. */
    static String progresso(Missao m) {
        int etapa = m.getEstado().getEtapa();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 1; i <= 3; i++) {
            sb.append(i <= etapa ? '#' : '-');
        }
        return sb.append("] ").append(m.getEstado().getDescricao()).toString();
    }

    static String resumoMissao(Missao m) {
        return String.format("#%d %s | %s | Equipa: %d | Descobertas: %d",
                m.getId(), m.getDesignacao(), progresso(m), m.getEquipa().size(), m.getNumeroDescobertas());
    }

    static String resumoMissaoComColonia(Missao m) {
        return String.format("#%d %s | %s | Colónia: %s | Gestor: %s | Equipa: %d | Descobertas: %d",
                m.getId(), m.getDesignacao(), progresso(m), m.getColonia().getNome(),
                m.getGestor().getNome(), m.getEquipa().size(), m.getNumeroDescobertas());
    }

    static String resumoHabitante(Habitante h) {
        return String.format("#%d %s (%s) | %s | %s", h.getId(), h.getNome(),
                h.getTipo().getDescricao(), h.getProfissao(), h.getColonia().getNome());
    }

    static String resumoGestor(GestorColonia g) {
        return String.format("#%d %s <%s> | Colónia: %s | Missões: %d (%d ativas)",
                g.getId(), g.getNome(), g.getEmail(), g.getColonia().getNome(),
                g.getNumeroMissoesSupervisionadas(), g.getNumeroMissoesAtivas());
    }

    static String resumoColonia(Colonia c) {
        return String.format("#%d %s (planeta %s) | Habitantes: %d | Missões: %d (%d concluídas)",
                c.getId(), c.getNome(), c.getPlaneta(), c.getHabitantes().size(),
                c.getMissoes().size(), c.getNumeroMissoesConcluidas());
    }

    static String descoberta(Descoberta d) {
        return String.format("#%d [%s] %s por %s - %s", d.getId(), d.getTipo().getDescricao(),
                d.getData().format(DATA), d.getHabitante().getNome(), d.getDescricao());
    }

    /** Ficha completa de uma missao, com equipa e descobertas. */
    static void detalheMissao(Consola c, Missao m) {
        c.linhaVazia();
        c.escreverLinha("Missão #" + m.getId() + " - " + m.getDesignacao());
        c.escreverLinha("  Objetivo : " + m.getObjetivo());
        c.escreverLinha("  Colónia  : " + m.getColonia().getNome() + " (" + m.getColonia().getPlaneta() + ")");
        c.escreverLinha("  Gestor   : " + m.getGestor().getNome());
        c.escreverLinha("  Progresso: " + progresso(m));
        List<Habitante> equipa = m.getEquipa();
        c.escreverLinha("  Equipa (" + equipa.size() + "):");
        if (equipa.isEmpty()) {
            c.escreverLinha("    (sem participantes)");
        }
        for (Habitante h : equipa) {
            c.escreverLinha("    - " + h.getNome() + " (" + h.getTipo().getDescricao() + ")");
        }
        c.escreverLinha("  Descobertas (" + m.getNumeroDescobertas() + "):");
        if (m.getDescobertas().isEmpty()) {
            c.escreverLinha("    (nenhuma registada)");
        }
        for (Descoberta d : m.getDescobertas()) {
            c.escreverLinha("    - " + descoberta(d));
        }
    }

    static void dadosHabitante(Consola c, Habitante h) {
        c.linhaVazia();
        c.escreverLinha("ID          : " + h.getId());
        c.escreverLinha("Nome        : " + h.getNome());
        c.escreverLinha("Email       : " + h.getEmail());
        c.escreverLinha("Profissão   : " + h.getProfissao());
        c.escreverLinha("Tipo        : " + h.getTipo().getDescricao());
        c.escreverLinha(String.format("%-12s: %s", "Específico", h.getCaracteristicaEspecifica()));
        c.escreverLinha("Colónia     : " + h.getColonia().getNome() + " (" + h.getColonia().getPlaneta() + ")");
    }
}
