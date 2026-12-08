package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Sistema implements Serializable {

    private List<Colonia> colonias;
    private ListaUtilizadores listaUtilizadores;

    // Construtor
    public Sistema(){
        colonias = new ArrayList<>();
        listaUtilizadores = new ListaUtilizadores();
    }

    // Adicionar uma colónia
    public boolean adicionarColonia(Colonia colonia){

        if (colonia == null){
            return false;
        }
        if (procurarColoniaPorId(colonia.getId()) != null){// se o metodo procurarColoniaPorId retornar diferente de null significa que ja existe uma colonia com esse id, logo nao podemos adicionar outra com o mesmo id
            return false;
        }

        colonias.add(colonia);
        return true;
    }

    // Procurar uma colónia pelo ID
    public Colonia procurarColoniaPorId(int id){

        for (Colonia colonia : colonias){

            if (colonia.getId() == id){// se o id da colonia for igual ao id que estamos a procurar, retorna a colonia
                return colonia;
            }
        }
        return null;
    }

    // Remover uma colónia pelo ID
    public boolean removerColonia(int id) {

        Colonia colonia = procurarColoniaPorId(id);//colonia guarda o resultado do metodo procurarColoniaPorId
        if (colonia == null){//colonia nao encontrada
            return false;
        }
        colonias.remove(colonia);//se nao é null é porque encontramos e vamos então remover a colonia da lista  
        return true;
    }

    // Registar um utilizador no sistema
    public boolean registarUtilizador(Utilizador utilizador) {
        return listaUtilizadores.adicionarUtilizador(utilizador);
    }

    // Procurar um utilizador pelo email
    public Utilizador procurarUtilizadorPorEmail(String email) {
        return listaUtilizadores.procurarPorEmail(email);
    }

    // Remover um utilizador pelo email
    public boolean removerUtilizador(String email) {
        return listaUtilizadores.removerUtilizador(email);
    }

    // Devolver a lista de colónias
    public List<Colonia> getColonias() {
        return new ArrayList<>(colonias);
    }

    // Devolver a lista de utilizadores
    public ListaUtilizadores getListaUtilizadores() {
        return listaUtilizadores;
    }
}
