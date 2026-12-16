
package backend;

public class Explorador extends Habitante {

    private static final long serialVersionUID = 1L;
    private String localDeExploracao;

    public Explorador(String nome, String email, String password,
            String profissao, String localDeExploracao) {

        super(nome, email, password, profissao);
        this.localDeExploracao = localDeExploracao;
    }

    public String getLocalDeExploracao() {
        return localDeExploracao;
    }

    public void setLocalDeExploracao(String localDeExploracao) {

        if (localDeExploracao != null && !localDeExploracao.isBlank()) {
            this.localDeExploracao = localDeExploracao;
        }
    }
}
