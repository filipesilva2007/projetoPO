
package backend;

import java.io.Serializable;

public abstract class Utilizador implements Serializable {

    private String nome;
    private String email;
    private String password;

    public Utilizador(String nome, String email, String password) {

        this.nome = nome;
        this.email = email;
        this.password = password;
    }

    // Getters

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Verificar palavra-passe

    public boolean verificarPassword(String password) {
        return this.password != null && this.password.equals(password);
    }
}
