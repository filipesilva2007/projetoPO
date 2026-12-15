
package backend;

public class Cientista extends Habitante {

    private static final long serialVersionUID = 1L;
    private String areaCientifica;

    public Cientista(String nome, String email, String password,
            String profissao, String areaCientifica) {

        super(nome, email, password, profissao);
        this.areaCientifica = areaCientifica;
    }

    public String getAreaCientifica() {
        return areaCientifica;
    }

    public void setAreaCientifica(String areaCientifica) {

        if (areaCientifica != null && !areaCientifica.isBlank()) {
            this.areaCientifica = areaCientifica;
        }
    }
}
