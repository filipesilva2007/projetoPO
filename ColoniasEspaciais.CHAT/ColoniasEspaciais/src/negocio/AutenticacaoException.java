package negocio;

/** Falha de autenticacao ou de verificacao de password. */
public class AutenticacaoException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public AutenticacaoException(String mensagem) {
        super(mensagem);
    }
}
