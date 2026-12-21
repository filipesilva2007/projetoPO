package backend;

public class AdminColonia extends Utilizador{ // o administrador da colonia vai ter exatamente a mesma estrutura da classe mae, apenas utilizamos pois assim podemos procurar pelo "papel" dele

    private static final long serialVersionUID = 1L;//usado para serializaçao

    public AdminColonia(String nome, String email, String password) {

        super(nome, email, password);

    }
}
