package negocio;

/** Tentativa de criar algo que ja existe (colonia, email, missao, descoberta...). */
public class DuplicadoException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public DuplicadoException(String mensagem) {
        super(mensagem);
    }
}
