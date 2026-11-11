public class explorador extends Habitante{
    private String localDeExploracao;
    
    public explorador(String nome, String email, String profissao, String localDeExploracao){
        super(nome, email, profissao);
        this.localDeExploracao=localDeExploracao;
    }
    
    //getter
    
    public String getLocalDeExploracao(){
        return localDeExploracao;
    }
    
    //setter
    
    public void setLocalDeExploracao(String localDeExploracao){
        this.localDeExploracao = localDeExploracao;
    }

}