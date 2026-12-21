package backend;

public class Engenheiro extends Habitante {

    private static final long serialVersionUID = 1L;//usado para serializar
    private String especialidade;

    public Engenheiro(String nome, String email, String password,String profissao, String especialidade) {

        super(nome, email, password, profissao);//chama o construtor da classe Habitante para inicializar os atributos herdados
        this.especialidade = especialidade;//inicializa o atributo especialidade do engenheiro
    }

    public String getEspecialidade(){
        return especialidade;
    }

    public void setEspecialidade(String especialidade){

        if (especialidade != null && !especialidade.isBlank()){//verifica se a especialidade não é nula e não está em branco
            this.especialidade = especialidade;
        }
    }
}
