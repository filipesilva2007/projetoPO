package backend;

import java.io.Serializable;

public abstract class Utilizador implements Serializable{
    
    private String nome;
    private String email;
    
    public Utilizador(String nome, String email){
        
        this.nome=nome;
        this.email=email;
    }
    
    //getters
    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }
    
    //setters
    
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setEmail(String email){
        this.email = email;
    }
}