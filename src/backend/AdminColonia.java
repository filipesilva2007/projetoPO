package backend;
public class AdminColonia extends Utilizador {
    private static int totalIdAdmin=0;// id unico de admin
	private int idAdmin;
    
    public AdminColonia(String nome, String email, String password){
        super(nome, email, password);
        totalIdAdmin++;
        this.idAdmin=totalIdAdmin;
    }
    
    //getter
    public int getIdAdmin(){
        return idAdmin;
    }
    static int getTotalIdAdmin(){
        return totalIdAdmin;
    }

    //setter
    static void setTotalIdAdmin(int totalIdAdmin){
        AdminColonia.totalIdAdmin = totalIdAdmin;
    }
}
