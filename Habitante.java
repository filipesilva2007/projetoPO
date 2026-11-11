public class Habitante extends Utilizador{
    private static int totalIdHabitante=0;// este id é o id de habitante que é para todos os utilizadores terem independemente do seu papel
	private int idHabitante;
    private String profissao;
    
    public Habitante(String nome, String email, String profissao){
        super(nome, email);
        totalIdHabitante++;
        this.idHabitante=totalIdHabitante;
        this.profissao=profissao;
    }
    //getter

    public int getIdHabitante(){
        return idHabitante;
    }

    public String getProfissao(){
        return profissao;
    }
    
    //setter
    
    public void setProfissao(String profissao){
        this.profissao = profissao;
    }
    
}
