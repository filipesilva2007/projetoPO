package negocio;

/** Habitante dedicado a exploracao do terreno (sem caracteristicas especificas adicionais). */
public class Explorador extends Habitante {
    private static final long serialVersionUID = 1L;

    Explorador(int id, String nome, String email, String password, String profissao,
               Colonia colonia) throws DadosInvalidosException {
        super(id, nome, email, password, profissao, colonia);
    }

    @Override
    public TipoHabitante getTipo() {
        return TipoHabitante.EXPLORADOR;
    }

    @Override
    public String getCaracteristicaEspecifica() {
        return "Sem características específicas";
    }
}
