package negocio;

/**
 * Excecao base de todos os erros previsiveis da camada de negocio.
 * E uma excecao verificada: a interface e obrigada a tratar e a mostrar o erro ao utilizador.
 */
public class NegocioException extends Exception {
    private static final long serialVersionUID = 1L;

    public NegocioException(String mensagem) {
        super(mensagem);
    }

    public NegocioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
