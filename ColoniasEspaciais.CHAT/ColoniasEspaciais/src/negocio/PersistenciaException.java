package negocio;

/** Erro ao gravar ou ler o ficheiro de dados. */
public class PersistenciaException extends NegocioException {
    private static final long serialVersionUID = 1L;

    public PersistenciaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
