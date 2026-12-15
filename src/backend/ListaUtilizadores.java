
package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class ListaUtilizadores implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Utilizador> utilizadores;

    public ListaUtilizadores() {
        utilizadores = new ArrayList<>();
    }

    // Adicionar utilizador

    public boolean adicionarUtilizador(Utilizador utilizador) {

        if (utilizador == null ||
                utilizador.getEmail() == null ||
                utilizador.getEmail().isBlank()) {
            return false;
        }

        if (existeEmail(utilizador.getEmail())) {
            return false;
        }

        utilizadores.add(utilizador);
        return true;
    }

    // Verificar se existe email

    public boolean existeEmail(String email) {

        if (email == null || email.isBlank()) {
            return false;
        }

        for (Utilizador utilizador : utilizadores) {

            if (utilizador.getEmail() != null &&
                    utilizador.getEmail().equalsIgnoreCase(email.trim())) {
                return true;
            }
        }

        return false;
    }

    // Procurar utilizador

    public Utilizador procurarPorEmail(String email) {

        if (email == null || email.isBlank()) {
            return null;
        }

        for (Utilizador utilizador : utilizadores) {

            if (utilizador.getEmail() != null &&
                    utilizador.getEmail().equalsIgnoreCase(email.trim())) {
                return utilizador;
            }
        }

        return null;
    }

    // Remover utilizador

    public boolean removerUtilizador(String email) {

        Utilizador utilizador = procurarPorEmail(email);

        if (utilizador == null) {
            return false;
        }

        utilizadores.remove(utilizador);
        return true;
    }

    // Devolver lista de utilizadores

    public List<Utilizador> getUtilizadores() {
        return new ArrayList<>(utilizadores);
    }
}
