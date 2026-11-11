public class engenheiro extends Habitante{
    private String especialidade;
    
    public engenheiro(String nome, String email, String profissao, String especialidade){
        super(nome, email, profissao);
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