package backend;

public class Cientista extends Habitante{ //o cientista é um habitante, logo herda os atributos da classe mae

    private static final long serialVersionUID = 1L;//para serializaçao
    private String areaCientifica;

    public Cientista(String nome, String email, String password,String profissao, String areaCientifica){

        super(nome, email, password, profissao);//alem de herdar os atributos da classe mae 
        this.areaCientifica = areaCientifica;//o cientista tem um atributo extra que é a sua area cientifica
    }

    public String getAreaCientifica(){//getter para devolver a area cientifica do cientista
        return areaCientifica;
    }

    public void setAreaCientifica(String areaCientifica){

        if (areaCientifica != null && !areaCientifica.isBlank()){//se a area cientifica nao for nula nem vazia, entao podemos alterar o valor da area cientifica do cientista
            this.areaCientifica = areaCientifica;
        }
    }
}
