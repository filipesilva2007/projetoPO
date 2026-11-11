public class Descoberta {
    private static int totalIdDescoberta = 0;
    private int idDescoberta;
    private Missao missaoAssociada;
    private Habitante habitanteResponsavel;
    private String tipoDescoberta;
    private String data; // Podes usar String para simplificar, ou LocalDate
    private String descricao;

    // Construtor
    public Descoberta(Missao missaoAssociada, Habitante habitanteResponsavel, String tipoDescoberta, String data, String descricao) {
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

    public String getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }

    // Setters
    public void setTipoDescoberta(String tipoDescoberta) {
        this.tipoDescoberta = tipoDescoberta;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Descoberta [ID=" + idDescoberta + 
               ", Tipo=" + tipoDescoberta + 
               ", Missão=" + (missaoAssociada != null ? missaoAssociada.getDesignacao() : "N/A") + 
               ", Responsável=" + (habitanteResponsavel != null ? habitanteResponsavel.getNome() : "N/A") + 
               ", Data=" + data + 
               ", Descrição=" + descricao + "]";
    }
}
