package negocio;

/** Operacao que viola uma regra de negocio (ex.: alterar uma missao concluida). */
public class OperacaoInvalidaException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
