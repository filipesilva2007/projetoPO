
package backend;

import java.time.LocalDate;
import java.io.Serializable;

public class Descoberta implements Serializable {

    private static final long serialVersionUID = 1L;

    private static int totalIdDescoberta = 0;

    private int idDescoberta;
    private Missao missaoAssociada;
    private Habitante habitanteResponsavel;
    private String tipoDescoberta;
    private LocalDate data;
    private String descricao;

    // Construtor

    public Descoberta(Missao missaoAssociada,
            Habitante habitanteResponsavel,
            String tipoDescoberta,
            LocalDate data,
            String descricao) {

        totalIdDescoberta++;

        this.idDescoberta = totalIdDescoberta;
        this.missaoAssociada = missaoAssociada;
        this.habitanteResponsavel = habitanteResponsavel;
        this.tipoDescoberta = tipoDescoberta;
        this.data = data;
        this.descricao = descricao;
    }

    // Getters

    public int getIdDescoberta() {
        return idDescoberta;
    }

    public Missao getMissaoAssociada() {
        return missaoAssociada;
    }

    public Habitante getHabitanteResponsavel() {
        return habitanteResponsavel;
    }

    public String getTipoDescoberta() {
        return tipoDescoberta;
    }

    public LocalDate getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }

    // Getter e setter do contador de IDs

    static int getTotalIdDescoberta() {
        return totalIdDescoberta;
    }

    static void setTotalIdDescoberta(int totalIdDescoberta) {
        Descoberta.totalIdDescoberta = totalIdDescoberta;
    }

    // Setter

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // toString

    @Override
    public String toString() {
        return "Descoberta [ID=" + idDescoberta
                + ", Tipo=" + tipoDescoberta
                + ", Missão=" + (missaoAssociada != null
                        ? missaoAssociada.getDesignacao() : "Sem missão")
                + ", Responsável=" + (habitanteResponsavel != null
                        ? habitanteResponsavel.getNome() : "Sem responsável")
                + ", Data=" + data
                + ", Descrição=" + descricao + "]";
    }
}
