package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Sistema implements Serializable{

    private static final long serialVersionUID = 1L;//usado para serializar

    private List<Colonia> colonias;
    private ListaUtilizadores listaUtilizadores;

    // Construtor

    public Sistema(){
        colonias = new ArrayList<>();//inicializa a lista de colonias vazia
        listaUtilizadores = new ListaUtilizadores();//inicializa a lista de utiliadores
    }

    // Gestão de colónias

    public boolean adicionarColonia(Colonia colonia){

        if (colonia == null){//verifica se a colonia é nula
            return false;
        }

        if (procurarColoniaPorId(colonia.getId()) != null){//impede a duplicaçao de ids, quer dizer que ja existe essa colonia
            return false;
        }
        if (colonia.getNome() == null || colonia.getNome().isBlank()){//verifica se a colonia tem nome 
        return false;
        }

        if (colonia.getPlaneta() == null || colonia.getPlaneta().isBlank()){//verifica se tem um planeta 
        return false;
        }

        // Não permite criar outra colónia com o mesmo nome
        for (Colonia existente : colonias){//percorre a lista de colonias
            if (existente.getNome() != null && colonia.getNome() != null && existente.getNome().trim().equalsIgnoreCase(colonia.getNome().trim())){
                //compara 2 colonias com nome nao nulo e ve se ignorando maiusculas e minusculas e ignorando os espaços no incicio e fim, elas aao iguais
                return false;//caso tenham o mesmo nome nessa condiçao, nao permitimos adicionar essa colonia
            }
        }
        colonias.add(colonia);
        return true;
    }

    public Colonia procurarColoniaPorId(int id){

        for (Colonia colonia : colonias){//percorremos a lista de colonias
            if (colonia.getId() == id){//comparamos o id da colonia, se for igual da return da colonia existente
                return colonia;
            }
        }

        return null;
    }

    public boolean removerColonia(int id){

    Colonia colonia = procurarColoniaPorId(id);
    // Verificar se a colonia existe
    if (colonia == null){// colonia fica com o resultado do metodo procurarColoniaPorId, se é null é porque nao existe essa colonia 
        return false;
    }

    // Verificar se ainda tem habitantes ou gestores
    if (!colonia.getHabitantes().isEmpty() || !colonia.getGestores().isEmpty()){//tendo habitantes ou gestores nao deixamos que a colonia seja removida
        return false;
    }

    // Remover a colonia do sistema
    colonias.remove(colonia);
    return true;
    }

    public List<Colonia> getColonias(){
        return new ArrayList<>(colonias);//devolve uma copia da lista de colonias
    }

    // Gestão de utilizadores
    public boolean registarUtilizador(Utilizador utilizador){

    if (utilizador == null || utilizador.getNome() == null || utilizador.getNome().isBlank() || utilizador.getEmail() == null || utilizador.getEmail().isBlank()){
        //se o utilizador for nulo, ou nao tiver nome ou email nao permite adiciona-lo
        return false;
    }

    // Verificar se o email já existe
    if (listaUtilizadores.existeEmail(utilizador.getEmail())){
        return false;
    }

    // Registar o utilizador
    if (!listaUtilizadores.adicionarUtilizador(utilizador)){
        return false;
    }

    // Atribuir o ID apenas depois do registo ser aceite
    if (utilizador instanceof Habitante){
        ((Habitante) utilizador).atribuirId();
    }

    else if (utilizador instanceof GestorColonia){//verifica a que classe pertence e so aí atriu o id
        ((GestorColonia) utilizador).atribuirId();
    }

    return true;
    }

    public Utilizador procurarUtilizadorPorEmail(String email){
        return listaUtilizadores.procurarPorEmail(email);//pesquisa pelo email na lista de utilizadores
    }

    public boolean removerUtilizador(String email){

        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (utilizador == null){// se é nulo é porque nao existe
            return false;
        }

        // Verificar se é habitante
        if (utilizador instanceof Habitante){

            Habitante habitante = (Habitante) utilizador;

            // Não permite remover se ainda pertencer a uma colónia
            if (habitante.getColonia() != null){
                return false;
            }

            // Não permite remover se ainda tiver missões
            if (!habitante.getMissoes().isEmpty() || !habitante.getHistoricoParticipacoes().isEmpty()){
                return false;
            }
        }

        // Verificar se é gestor
        if (utilizador instanceof GestorColonia){

            GestorColonia gestor = (GestorColonia) utilizador;

            // Não permite remover se ainda pertencer a uma colónia
            if (gestor.getColonia() != null){
                return false;
            }

            // Não permite remover se supervisionar missões
            if (gestor.calcularMissoesSupervisionadas() > 0){
                return false;
            }
        }

        return listaUtilizadores.removerUtilizador(email);
    }

    public ListaUtilizadores getListaUtilizadores(){
        return listaUtilizadores;
    }

    // Associação de habitantes a colónias

    public boolean adicionarHabitanteAColonia(int idColonia, String email) {

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof Habitante)){//verifica se a colonia existe e se o utilizador é do tipo habitante
            return false;
        }

        Habitante habitante = (Habitante) utilizador;

        return colonia.adicionarHabitante(habitante);
    }

    public boolean removerHabitanteDaColonia(int idColonia, String email){

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof Habitante)){//verifica se a colonia existe e se o utilizador é do tipo habitante
            return false;
        }

        Habitante habitante = (Habitante) utilizador;

        return colonia.removerHabitante(habitante);
    }

    // Associação de gestores a colónias

    public boolean adicionarGestorAColonia(int idColonia, String email) {

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof GestorColonia)) {//verifica se a colonia existe e se o utilizador é um gestor
            return false;
        }

        GestorColonia gestor = (GestorColonia) utilizador;

        return colonia.adicionarGestor(gestor);
    }

    public boolean removerGestorDaColonia(int idColonia, String email){

        Colonia colonia = procurarColoniaPorId(idColonia);
        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (colonia == null || !(utilizador instanceof GestorColonia)){//verifica se a colonia existe e se o utilizador é um gestor
            return false;
        }

        GestorColonia gestor = (GestorColonia) utilizador;

        return colonia.removerGestor(gestor);
    }

    // Autenticação

    public Utilizador autenticarUtilizador(String email, String password){

        if (email == null || email.isBlank() || password == null || password.isBlank()){//verifica se as credenciais do utilizador sao vazias ou nulas
            return null;
        }

        Utilizador utilizador = procurarUtilizadorPorEmail(email);

        if (utilizador != null && utilizador.verificarPassword(password)){//valida se o utilizador existe e se a password corresponde
            return utilizador;
        }

        return null;
    }
}
