package negocio;

/**
 * Tipos de habitante. Funciona tambem como fabrica: a interface percorre os valores
 * do enum sem precisar de conhecer as subclasses concretas de Habitante.
 */
public enum TipoHabitante {
    CIENTISTA("Cientista", "Área científica principal"),
    ENGENHEIRO("Engenheiro", "Especialidade técnica"),
    EXPLORADOR("Explorador", null);

    private final String descricao;
    private final String rotuloCaracteristica;

    TipoHabitante(String descricao, String rotuloCaracteristica) {
        this.descricao = descricao;
        this.rotuloCaracteristica = rotuloCaracteristica;
    }

    public String getDescricao() {
        return descricao;
    }

    /** Nome da caracteristica especifica deste tipo (null se nao tiver). */
    public String getRotuloCaracteristica() {
        return rotuloCaracteristica;
    }

    public boolean temCaracteristica() {
        return rotuloCaracteristica != null;
    }

    /** Cria o habitante concreto correspondente a este tipo. */
    Habitante criar(int id, String nome, String email, String password, String profissao,
                    Colonia colonia, String caracteristica) throws DadosInvalidosException {
        switch (this) {
            case CIENTISTA:
                return new Cientista(id, nome, email, password, profissao, colonia, caracteristica);
            case ENGENHEIRO:
                return new Engenheiro(id, nome, email, password, profissao, colonia, caracteristica);
            default:
                return new Explorador(id, nome, email, password, profissao, colonia);
        }
    }

    @Override
    public String toString() {
        return descricao;
    }
}
