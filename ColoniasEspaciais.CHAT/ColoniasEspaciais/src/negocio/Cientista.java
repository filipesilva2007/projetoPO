package negocio;

/** Habitante cuja funcao principal e a investigacao cientifica. */
public class Cientista extends Habitante {
    private static final long serialVersionUID = 1L;

    private final String areaCientifica;

    Cientista(int id, String nome, String email, String password, String profissao,
              Colonia colonia, String areaCientifica) throws DadosInvalidosException {
        super(id, nome, email, password, profissao, colonia);
        this.areaCientifica = Validacao.texto("Área científica principal", areaCientifica);
    }

    public String getAreaCientifica() {
        return areaCientifica;
    }

    @Override
    public TipoHabitante getTipo() {
        return TipoHabitante.CIENTISTA;
    }

    @Override
    public String getCaracteristicaEspecifica() {
        return "Área científica principal: " + areaCientifica;
    }
}
