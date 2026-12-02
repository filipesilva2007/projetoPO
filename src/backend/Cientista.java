package backend;
public class Cientista extends Habitante{
    private String areaCientifica;
    
    public Cientista(String nome, String email, String profissao, String areaCientifica){
        super(nome, email, profissao);
        this.areaCientifica=areaCientifica;
    }
    
    //getter
    
    public String getAreaCientifica(){
        return areaCientifica;
    }
    
    //setter
    
    public void setAreaCientifica(String areaCientifica){
        this.areaCientifica = areaCientifica;
    }

}