
package backend;

public class AdminColonia extends Utilizador {

    private static final long serialVersionUID = 1L;
    private static int totalIdAdmin = 0;

    private int idAdmin;

    public AdminColonia(String nome, String email, String password) {

        super(nome, email, password);

        totalIdAdmin++;
        this.idAdmin = totalIdAdmin;
    }

    // Getter

    public int getIdAdmin() {
        return idAdmin;
    }

    // Contador de IDs

    static int getTotalIdAdmin() {
        return totalIdAdmin;
    }

    static void setTotalIdAdmin(int total) {
        totalIdAdmin = total;
    }
}
