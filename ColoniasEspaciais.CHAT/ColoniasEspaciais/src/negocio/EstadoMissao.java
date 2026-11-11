package negocio;

/** Estados possiveis de uma missao, pela ordem do seu ciclo de vida. */
public enum EstadoMissao {
    PLANEADA("Planeada"),
    EM_CURSO("Em curso"),
    CONCLUIDA("Concluída");

    private final String descricao;

    EstadoMissao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    /** Etapa do ciclo de vida (1 a 3), usada para mostrar o progresso. */
    public int getEtapa() {
        return ordinal() + 1;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
