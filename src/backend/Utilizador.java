package backend;

import java.io.Serializable;

public abstract class Utilizador implements Serializable {

    private static final long serialVersionUID = 1L;//usado para serializar

    private String nome;
    private String email;
    private String password;

    public Utilizador(String nome, String email, String password) {
        this.nome = nome;
        this.email = email;
        this.password = password;
    }

    // Getters

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    // Setters

    public void setNome(String nome){
        if (nome != null && !nome.isBlank()){//verifica se o nome é nulo ou apenas tem espaços em branco
            this.nome = nome.trim();//tira os espacos das pontas do nome
        }
    }

    public void setEmail(String email) {
        if (email != null && !email.isBlank()){// mesma verificaçao, ve se é nulo e retira os espaços em branco
            this.email = email.trim();
        }
    }

    public void setPassword(String password){//novamente a mesma coisa
        if (password != null && !password.isBlank()){
            this.password = password;
        }
    }

    // Verificar palavra-passe

    public boolean verificarPassword(String password) {
        return this.password != null && this.password.equals(password);//ve se a password é nula e se é igual á introduzida
    }
}
