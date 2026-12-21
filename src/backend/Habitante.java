package backend;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitante extends Utilizador{

    private static final long serialVersionUID = 1L;//usado para serializar
    private static int totalIdHabitante = 0;//contador global de ids

    private int idHabitante;//id unico que vamos atribuir a cada habitante criado
    private String profissao;
    private Colonia colonia;
    private List<Missao> missoes;
    private List<Missao> historicoParticipacoes;//lista de missões em que o habitante participou
    //  mesmo que este seja removido da colónia, para guardar o histórico de participações do habitante

    // Construtor

    public Habitante(String nome, String email, String password, String profissao) {

        super(nome, email, password);//chama o construtor da classe Utilizador para inicializar os atributos herdados

        this.profissao = profissao;
        this.missoes = new ArrayList<>();
        this.historicoParticipacoes = new ArrayList<>();
        //iniciamos a lista de missões e a lista de histórico de participações como listas vazias
    }

    // Getters

    public int getIdHabitante(){
        return idHabitante;
    }

    public String getProfissao(){
        return profissao;
    }

    public Colonia getColonia(){
        return colonia;
    }

    public List<Missao> getMissoes(){//retorna uma copia da lista de missões
        return new ArrayList<>(missoes);
    }

    public List<Missao> getHistoricoParticipacoes(){
        inicializarHistorico();//garante que a lista de histórico de participações não é nula
        return new ArrayList<>(historicoParticipacoes);//retorna uma copia da lista de histórico de participações
    }

    // Compatibilidade com ficheiros guardados antes da criação do histórico
    private void inicializarHistorico(){//garante que a lista de histórico de participações não é nula
        if (historicoParticipacoes == null){
            historicoParticipacoes = new ArrayList<>();
        }
    }

    // Contador de IDs

    static int getTotalIdHabitante(){
        return totalIdHabitante;
    }

    static void setTotalIdHabitante(int total){
        totalIdHabitante = total;
    }

    // Setters

    public void setProfissao(String profissao){

        if (profissao != null && !profissao.isBlank()){//verifica se a profissão não é nula e não está em branco
            this.profissao = profissao;
        }
    }

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }


    void atribuirId(){//atribui um id unico a cada habitante criado,se o id do habitante for 0, significa que este ainda não tem um id atribuido

        if (idHabitante == 0) {
            totalIdHabitante++;
            idHabitante = totalIdHabitante;
        }
    }

    // Gestão de missões

    public void adicionarMissao(Missao missao){//regista nova missao 

        inicializarHistorico();//garante que a lista de histórico de participações esta inicializada

        if (missao != null && !missoes.contains(missao)){//verifica se a missão não é nula e se ainda não está na lista de missões do habitante
            // Se voltar a participar numa missão, deixa de estar apenas no histórico
            historicoParticipacoes.remove(missao);//tira do historico
            missoes.add(missao);//adiciona à lista de missões atuais
        }
    }

    public void removerMissao(Missao missao){

        if (missao != null){//verifica se a missão não é nula
            missoes.remove(missao);
        }
    }

    public void guardarParticipacaoHistorica(Missao missao){

        inicializarHistorico();

        if (missao != null && !historicoParticipacoes.contains(missao)){//verifica se a missão não é nula 
        // e se ainda não está na lista de histórico de participações do habitante
            historicoParticipacoes.add(missao);
        }
    }

    // Estatísticas

    public int calcularNumeroMissoes(){

        inicializarHistorico();//historico inicializado 
        int total = 0;//contador de missões concluídas
        List<Missao> todasMissoes = new ArrayList<>(missoes);//cria uma lista de todas as missões atuais do habitante

        for (Missao missao : historicoParticipacoes){//percorre todas as missões do histórico de participações do habitante
            if (!todasMissoes.contains(missao)){//verifica se a missão do histórico de participações não está na lista de todas as missões atuais do habitante
                todasMissoes.add(missao);
            }
        }

        for (Missao missao : todasMissoes){//percorre todas as missões do habitante, incluindo as do histórico de participações
            if (missao.getEstado() == EstadoMissao.CONCLUIDA){
                total++;//incrementa o contador de missões concluídas
            }
        }
        return total;
    }

    public int calcularNumeroDescobertas(){

        inicializarHistorico();//historico inicializado
        int total = 0;
        List<Missao> todasMissoes = new ArrayList<>(missoes);//cria uma lista de todas as missões atuais do habitante

        for (Missao missao : historicoParticipacoes){//percorre todas as missões do histórico de participações do habitante
            if (!todasMissoes.contains(missao)){//verifica se a missão do histórico de participações não está na lista de todas as missões atuais do habitante
                todasMissoes.add(missao);
            }
        }

        for (Missao missao : todasMissoes){//percorre todas as missões do habitante, incluindo as do histórico de participações
            for (Descoberta descoberta : missao.getDescobertas()){//percorre todas as descobertas da missão
                if (descoberta.getHabitanteResponsavel() == this){//verifica se o habitante é o responsável pela descoberta
                    total++;//incrementa o contador de descobertas
                }
            }
        }
        return total;
    }

}
