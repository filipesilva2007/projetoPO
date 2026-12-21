package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class ListaUtilizadores implements Serializable{

    private static final long serialVersionUID = 1L;//usado para serializar

    private List<Utilizador> utilizadores;//lista de utilizadores, assim podemos adicionar e remover utilizadores da lista

    public ListaUtilizadores(){
        utilizadores = new ArrayList<>();//inicializa a lista de utilizadores
    }

    // Adicionar utilizador

    public boolean adicionarUtilizador(Utilizador utilizador){

        if (utilizador == null ||utilizador.getEmail() == null ||utilizador.getEmail().isBlank()){//verifica se o utilizador é nulo ou se o email do utilizador é nulo ou está em branco
            return false;
        }

        if (existeEmail(utilizador.getEmail())){//verifica se o email do utilizador já existe na lista de utilizadores
            return false;
        }

        utilizadores.add(utilizador);
        return true;
    }

    // Verificar se existe email

    public boolean existeEmail(String email){//verifica se o email do utilizador já existe na lista de utilizadores

        if (email == null || email.isBlank()){
            return false;
        }
        for (Utilizador utilizador : utilizadores){//percorre a lista de utilizadores

            if (utilizador.getEmail() != null && utilizador.getEmail().equalsIgnoreCase(email.trim())){//verifica se o email do utilizador é igual
            //  ao email passado como parâmetro, ignorando maiúsculas e minúsculas e espacos em branco no início e no fim do email
                return true;
            }
        }

        return false;
    }

    // Procurar utilizador

    public Utilizador procurarPorEmail(String email){

        if (email == null || email.isBlank()){//verifica se o email é nulo ou está em branco
            return null;
        }

        for (Utilizador utilizador : utilizadores){//percorre a lista de utilizadores

            if (utilizador.getEmail() != null && utilizador.getEmail().equalsIgnoreCase(email.trim())){//verifica se o email do utilizador é igual
            //ao email passado como parâmetro, ignorando maiúsculas e minúsculas e espacos em branco no início e no fim do email e verifica se o email é nulo
                return utilizador;
            }
        }

        return null;
    }

    // Remover utilizador

    public boolean removerUtilizador(String email){

        Utilizador utilizador = procurarPorEmail(email);

        if (utilizador == null){//verifica se o utilizador é nulo
            return false;
        }
        utilizadores.remove(utilizador);
        return true;
    }

    // Devolver lista de utilizadores

    public List<Utilizador> getUtilizadores(){//devolve copia da lista de utilizadores 
        return new ArrayList<>(utilizadores);
    }
}
