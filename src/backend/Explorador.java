package backend;

public class Explorador extends Habitante{

    private static final long serialVersionUID = 1L;//usado para serializar
    private String localDeExploracao;

    public Explorador(String nome, String email, String password,String profissao, String localDeExploracao){

        super(nome, email, password, profissao);//chama o construtor da classe Habitante para inicializar os atributos herdados
        this.localDeExploracao = localDeExploracao;//inicializa o atributo localDeExploracao do explorador
    }

    public String getLocalDeExploracao(){
        return localDeExploracao;
    }

    public void setLocalDeExploracao(String localDeExploracao) {

        if (localDeExploracao != null && !localDeExploracao.isBlank()){//verifica se o local de exploração não é nulo e não está em branco
            this.localDeExploracao = localDeExploracao;
        }
    }
}
