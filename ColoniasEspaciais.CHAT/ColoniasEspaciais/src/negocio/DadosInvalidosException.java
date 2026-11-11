package negocio;

/** Dados em falta ou com formato invalido (nome vazio, email mal formado, etc.). */
public class DadosInvalidosException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
