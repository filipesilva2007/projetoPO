
package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Sistema implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Colonia> colonias;
    private ListaUtilizadores listaUtilizadores;

    // Construtor

    public Sistema() {
        colonias = new ArrayList<>();
        listaUtilizadores = new ListaUtilizadores();
    }

    // Gestão de colónias

    public boolean adicionarColonia(Colonia colonia) {

        if (colonia == null) {
            return false;
        }

        if (procurarColoniaPorId(colonia.getId()) != null) {
            return false;
        }
        if (colonia.getNome() == null || colonia.getNome().isBlank()) {
        return false;
        }

        if (colonia.getPlaneta() == null || colonia.getPlaneta().isBlank()) {
        return false;
        }

        // Não permite criar outra colónia com o mesmo nome
        for (Colonia existente : colonias) {
            if (existente.getNome() != null && colonia.getNome() != null &&
                    existente.getNome().trim().equalsIgnoreCase(colonia.getNome().trim())) {
                return false;
            }
        }

        colonias.add(colonia);
        return true;
    }

    public Colonia procurarColoniaPorId(int id) {

        for (Colonia colonia : colonias) {

            if (colonia.getId() == id) {
                return colonia;
            }
        }

        return null;
    }

    public boolean removerColonia(int id) {

    Colonia colonia = procurarColoniaPorId(id);

    // Verificar se a colonia existe
    if (colonia == null) {
        return false;
    }

    // Verificar se ainda tem habitantes ou gestores
    if (!colonia.getHabitantes().isEmpty() ||
            !colonia.getGestores().isEmpty()) {
        return false;
    }

    // Remover a colonia do sistema
    colonias.remove(colonia);

    return true;
    }

    public List<Colonia> getColonias() {
        return new ArrayList<>(colonias);
    }

    // Gestão de utilizadores

    public boolean registarUtilizador(Utilizador utilizador) {

    if (utilizador == null ||
            utilizador.getNome() == null ||
            utilizador.getNome().isBlank() ||
            utilizador.getEmail() == null ||
            utilizador.getEmail().isBlank()) {
        return false;
    }

    // Verificar se o email já existe
    if (listaUtilizadores.existeEmail(utilizador.getEmail())) {
        return false;
    }

    // Registar o utilizador
    if (!listaUtilizadores.adicionarUtilizador(utilizador)) {
        return false;
    }

    // Atribuir o ID apenas depois do registo ser aceite
    if (utilizador instanceof Habitante) {
        ((Habitante) utilizador).atribuirId();
    }

    else if (utilizador instanceof GestorColonia) {
        ((GestorColonia) utilizador).atribuirId();
    }

    return true;
}

    public Utilizador procurarUtilizadorPorEmail(String email) {
        return listaUtilizadores.procurarPorEmail(email);
    }

    public boolean removerUtilizador(String email) {

        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (utilizador == null) {
            return false;
        }

        // Verificar se é habitante
        if (utilizador instanceof Habitante) {

            Habitante habitante = (Habitante) utilizador;

            // Não permite remover se ainda pertencer a uma colónia
            if (habitante.getColonia() != null) {
                return false;
            }

            // Não permite remover se ainda tiver missões
            if (!habitante.getMissoes().isEmpty() ||
                    !habitante.getHistoricoParticipacoes().isEmpty()) {
                return false;
            }
        }

        // Verificar se é gestor
        if (utilizador instanceof GestorColonia) {

            GestorColonia gestor = (GestorColonia) utilizador;

            // Não permite remover se ainda pertencer a uma colónia
            if (gestor.getColonia() != null) {
                return false;
            }

            // Não permite remover se supervisionar missões
            if (gestor.calcularMissoesSupervisionadas() > 0) {
                return false;
            }
        }

        return listaUtilizadores.removerUtilizador(email);
    }

    public ListaUtilizadores getListaUtilizadores() {
        return listaUtilizadores;
    }

    // Associação de habitantes a colónias

    public boolean adicionarHabitanteAColonia(int idColonia, String email) {

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof Habitante)) {
            return false;
        }

        Habitante habitante = (Habitante) utilizador;

        return colonia.adicionarHabitante(habitante);
    }

    public boolean removerHabitanteDaColonia(int idColonia, String email) {

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof Habitante)) {
            return false;
        }

        Habitante habitante = (Habitante) utilizador;

        return colonia.removerHabitante(habitante);
    }

    // Associação de gestores a colónias

    public boolean adicionarGestorAColonia(int idColonia, String email) {

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof GestorColonia)) {
            return false;
        }

        GestorColonia gestor = (GestorColonia) utilizador;

        return colonia.adicionarGestor(gestor);
    }

    public boolean removerGestorDaColonia(int idColonia, String email) {

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof GestorColonia)) {
            return false;
        }

        GestorColonia gestor = (GestorColonia) utilizador;

        return colonia.removerGestor(gestor);
    }

    // Autenticação

    public Utilizador autenticarUtilizador(String email, String password) {

        if (email == null || email.isBlank() ||
                password == null || password.isBlank()) {
            return null;
        }

        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (utilizador != null && utilizador.verificarPassword(password)) {
            return utilizador;
        }

        return null;
    }
}
