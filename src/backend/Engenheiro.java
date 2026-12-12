package backend;
public class Engenheiro extends Habitante{
    private String especialidade;
    
    public Engenheiro(String nome, String email, String password, String profissao, String especialidade){
        super(nome, email, password, profissao);
        this.especialidade=especialidade;
    }
    
    //getter
    
    public String getEspecialidade(){
        return especialidade;
    }
    
    //setter
    
    public void setEspecialidade(String especialidade){
        this.especialidade = especialidade;
    }

}