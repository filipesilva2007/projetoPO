package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Missao implements Serializable {

    private static final long serialVersionUID = 1L;//usado para serializar 
    private static int totalIdMissao = 0;//total de missoes criadas
    private int idMissao;//id unico para cada missao
    private String designacao;
    private String objetivo;
    private List<Habitante> equipaParticipante;
    private List<Descoberta> descobertas;
    private GestorColonia gestorResponsavel;
    private EstadoMissao estado;

    // Construtor

    public Missao(String designacao, String objetivo, GestorColonia gestorResponsavel){

        totalIdMissao++;//contador total aumentado
        this.idMissao = totalIdMissao;//atribui novo id a esta missao
        this.designacao = designacao;
        this.objetivo = objetivo;
        this.gestorResponsavel = gestorResponsavel;
        this.equipaParticipante = new ArrayList<>();//inicializa os habitantes 
        this.descobertas = new ArrayList<>();//inicializa a lista de descobertas
        this.estado = EstadoMissao.PLANEADA;//estado inicial de todas as missoes
    }

    // Getters

    public int getIdMissao(){
        return idMissao;
    }

    public String getDesignacao(){
        return designacao;
    }

    public String getObjetivo(){
        return objetivo;
    }

    public List<Habitante> getEquipaParticipante(){
        return new ArrayList<>(equipaParticipante);//devolve a copia da lista de participantes na missao
    }

    public List<Descoberta> getDescobertas(){
        return new ArrayList<>(descobertas);//devolve a copia das descobertas da missao
    }

    public GestorColonia getGestorResponsavel(){
        return gestorResponsavel;
    }

    public EstadoMissao getEstado(){
        return estado;
    }

    // Setters

    public void setDesignacao(String designacao){
        this.designacao = designacao;
    }

    public void setObjetivo(String objetivo){
        this.objetivo = objetivo;
    }

    public void setGestorResponsavel(GestorColonia gestorResponsavel){

        if (gestorResponsavel == null || gestorResponsavel.getColonia() == null){//verifica se o gestor é numo ou pertence a uma colonia
            return;
        }

        // Se já existir gestor, o novo tem de pertencer à mesma colónia
        //verifica se a missao ja tem um gestor e compara as colónias dos 2 gestores, o atual e oque estamos a tentar colocar,
        // se as colonias forem diferentes, da true e sai do metodo
        if (this.gestorResponsavel != null && this.gestorResponsavel.getColonia() != gestorResponsavel.getColonia()){
            return;
        }

        // verifica se todos os habitantes da equipa pertencem à mesma colónia que o gestor responsável
        for (Habitante habitante : equipaParticipante){//percorre a lista de habitantes
            if (habitante.getColonia() != gestorResponsavel.getColonia()){//ve se cada habitante pertence a colonia do gestor
                return;
            }
        }

        this.gestorResponsavel = gestorResponsavel;//atualiza o gestor responsavel
    }

    // Alterar estado

    public void alterarEstado(EstadoMissao estado){
        if (estado != null) {
            this.estado = estado;
        }
    }

    // Gestão de participantes

    public boolean adicionarParticipante(Habitante habitante){

        if(estado== EstadoMissao.CONCLUIDA){
            return false;
        }
        if (habitante == null || equipaParticipante.contains(habitante)){//verifica se o habitante é nulo ou já participa na missao
            return false;
        }

        if (gestorResponsavel == null){// A missão tem de ter um gestor responsável
            return false;
        }

        
        if (gestorResponsavel.getColonia() == null){// O gestor tem de estar associado a uma colónia
            return false;
        }

        
        if (habitante.getColonia() != gestorResponsavel.getColonia()){// O habitante tem de pertencer à mesma colónia do gestor
            return false;
        }

        equipaParticipante.add(habitante);//se tudo for valido adicionamos o habitante á equipa da missao
        habitante.adicionarMissao(this);//regista essa missao no habitante

        return true;
    }

    public boolean removerParticipante(Habitante habitante){
        return removerParticipante(habitante, true);
    }

    // Permite distinguir a saída de um participante da eliminação da missão
    boolean removerParticipante(Habitante habitante, boolean guardarHistorico){

        if (habitante == null || !equipaParticipante.contains(habitante)){//verifica se o habitante é nulo ou esta na missao
            return false;
        }
        equipaParticipante.remove(habitante);//remove habitante da equipa
        habitante.removerMissao(this);//remove a missao da lista do habitante

        if (guardarHistorico){
            habitante.guardarParticipacaoHistorica(this);//guarda a participaçao no histórico do habitante
        }

        return true;
    }

    // Gestão de descobertas

    public boolean adicionarDescoberta(Descoberta descoberta){

        if (descoberta == null || descobertas.contains(descoberta)){//verifica se a descoberta é nula ou já foi adicionada
            return false;
        }

        // A descoberta tem de estar associada a esta missão
        if (descoberta.getMissaoAssociada() != this){
            return false;
        }

        // A descoberta tem de ter um habitante responsável
        if (descoberta.getHabitanteResponsavel() == null){
            return false;
        }

        // O responsável tem de participar na missão
        if (!equipaParticipante.contains(descoberta.getHabitanteResponsavel())){//verifica se o habitante que descobriu a descoberta está na equipa da missao
            return false;
        }

        if (estado != EstadoMissao.EM_CURSO){//verifica se a missao está a decorrer para poder contar como descoberta
            return false;
        }

        descobertas.add(descoberta);
        return true;
    }

    // Contadores de IDs

    static int getTotalIdMissao(){
        return totalIdMissao;
    }

    static void setTotalIdMissao(int total){
        totalIdMissao = total;//atualiza o contador
    }

    // toString

    @Override
    public String toString(){// sobrescreve o metodo toString para retornar uma string com as informações da missao
        return "Missão [ID=" + idMissao +
                ", Designação=" + designacao +
                ", Objetivo=" + objetivo +
                ", Estado=" + estado +
                ", Gestor=" + gestorResponsavel.getNome() +
                ", Nº Participantes=" + equipaParticipante.size() +
                ", Nº Descobertas=" + descobertas.size() + "]";
    }
}
