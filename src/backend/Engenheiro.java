
package backend;

public class Engenheiro extends Habitante {

    private static final long serialVersionUID = 1L;
    private String especialidade;

    public Engenheiro(String nome, String email, String password,
            String profissao, String especialidade) {

        super(nome, email, password, profissao);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {

        if (especialidade != null && !especialidade.isBlank()) {
            this.especialidade = especialidade;
        }
    }
}
