package negocio;

/** Habitante responsavel pela parte tecnica das missoes. */
public class Engenheiro extends Habitante {
    private static final long serialVersionUID = 1L;

    private final String especialidadeTecnica;

    Engenheiro(int id, String nome, String email, String password, String profissao,
               Colonia colonia, String especialidadeTecnica) throws DadosInvalidosException {
        super(id, nome, email, password, profissao, colonia);
        this.especialidadeTecnica = Validacao.texto("Especialidade técnica", especialidadeTecnica);
    }

    public String getEspecialidadeTecnica() {
        return especialidadeTecnica;
    }

    @Override
    public TipoHabitante getTipo() {
        return TipoHabitante.ENGENHEIRO;
    }

    @Override
    public String getCaracteristicaEspecifica() {
        return "Especialidade técnica: " + especialidadeTecnica;
    }
}
