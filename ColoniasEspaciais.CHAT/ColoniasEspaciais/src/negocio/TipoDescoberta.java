package negocio;

/** Categorias de descoberta: informacao cientifica, recursos e condicoes do planeta. */
public enum TipoDescoberta {
    INFORMACAO_CIENTIFICA("Informação científica"),
    RECURSO("Recurso"),
    CONDICOES_PLANETA("Condições do planeta");

    private final String descricao;

    TipoDescoberta(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
