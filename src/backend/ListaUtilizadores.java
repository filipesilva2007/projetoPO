package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class ListaUtilizadores implements Serializable {

    private List<Utilizador> utilizadores;

    public ListaUtilizadores(){
        utilizadores = new ArrayList<>();
    }

    // Adicionar um utilizador
    public boolean adicionarUtilizador(Utilizador utilizador){

        if (utilizador == null){
            return false;
        }
        if (existeEmail(utilizador.getEmail())){// se o metodo existeEmail retornar true significa que ja existe um utilizador com esse email, logo nao podemos adicionar outro com o mesmo email, dai dar return false na linha seguinte
            return false;
        }

        utilizadores.add(utilizador);
        return true;
    }

    // Verificar se já existe um utilizador com determinado email
    public boolean existeEmail(String email){

        if (email == null || email.isBlank()){// verifica se o meial é numo ou esta vazio ou so com espaços
            return false;
        }

        for (Utilizador utilizador : utilizadores){
            // .trim remove espaços em branco no inicio e no fim da string porque isso tava a dar erro
            if (utilizador.getEmail().equalsIgnoreCase(email.trim())){// equalsIgnoreCase compara duas strings ignorando maiusculas e minusculas
                return true;// se os 2 emails forem iguais retorna true, se não percorre toda a lista de emails e retorna false
            }
        }
        return false;
    }

    // Procurar um utilizador pelo email
    public Utilizador procurarPorEmail(String email){

        if (email == null || email.isBlank()){
            return null;
        }
        for (Utilizador utilizador : utilizadores){

            if (utilizador.getEmail().equalsIgnoreCase(email.trim())){// mesmo caso de a um bocado, ignora maiusculas e minusculas e espaços no inicio e no fim da string
                return utilizador;
            }
        }

        return null;
    }

    // Remover um utilizador pelo email
    public boolean removerUtilizador(String email){
        // Procurar o utilizador pelo email retorna o um utilizador do tipo Utilizador, entao neste metodo tambem precisamos de criar um utilizador do tipo Utilizador para guardar o resultado do metodo procurarPorEmail
        Utilizador utilizador = procurarPorEmail(email); // guardamos na variavel utilizador o resultado do metodo procurarPorEmail, que vai devolver o utilizador com o email, se existir, ou null se não existir
        if (utilizador == null){
            return false;// se nao encontrou vai sair do metodo e retornar false
        }
        //caso tenha encontrado, remove o utilizador da lista de utilizadores 
        utilizadores.remove(utilizador);
        return true;
    }

    // Devolver a lista de utilizadores
    public List<Utilizador> getUtilizadores(){
        return new ArrayList<>(utilizadores);
    }
}
