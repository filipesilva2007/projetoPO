package negocio;

/** Gere as colonias e monitoriza as missoes. */
public class Administrador extends Utilizador {
    private static final long serialVersionUID = 1L;

    Administrador(int id, String nome, String email, String password)
            throws DadosInvalidosException {
        super(id, nome, email, password);
    }

    @Override
    public String getPerfil() {
        return "Administrador";
    }
}
