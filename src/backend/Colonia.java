package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Colonia implements Serializable{

    private static final long serialVersionUID = 1L;
    private static int totalId = 0;//contador de IDs para cada colónia criada
    private int id;//para atribuir um id unico a cada colónia criada
    private String nome;
    private String planeta;

    private List<Habitante> habitantes;//assim interagimos diretamente com a classe Habitante, podendo entao adicionar e remover habitantes da colónia
    private List<GestorColonia> gestores;//o mesmo se trata para gestores, podemos adicionar e remover gestores da colónia
    private List<Missao> missoes;//o mesmo se trata para missões, podemos adicionar e remover missões da colónia

    // Construtor

    public Colonia(String nome, String planeta){

        totalId++;//incrementamos o contador total de ids
        this.id = totalId;//dizemos que o id da colonia criada é igual ao contador total de ids, assim cada colónia criada tem um id unico
        this.nome = nome;
        this.planeta = planeta;

        habitantes = new ArrayList<>();
        gestores = new ArrayList<>();
        missoes = new ArrayList<>();
    }

    // Getters

    public int getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getPlaneta(){
        return planeta;
    }

    public List<Habitante> getHabitantes(){
        return new ArrayList<>(habitantes);//retorna uma copia da lista de habitantes, assim nao podemos alterar a lista original de habitantes da colónia
    }

    public List<GestorColonia> getGestores(){
        return new ArrayList<>(gestores);//retorna uma copia da lista de gestores, assim nao podemos alterar a lista original de gestores da colónia
    }

    public List<Missao> getMissoes(){
        return new ArrayList<>(missoes);//retorna uma copia da lista de missões, assim nao podemos alterar a lista original de missões da colónia
    }

    // Contador de IDs

    static int getTotalId(){
        return totalId;
    }

    static void setTotalId(int totalId){
        Colonia.totalId = totalId;
    }

    // Setters
    //Continuem a comentar codigo aqui

    public void setNome(String nome){
        if (nome != null && !nome.isBlank()){//verifica se o nome nao é nulo e se nao é vazio
            this.nome = nome;
        }
    }

    public void setPlaneta(String planeta) {
        if (planeta != null && !planeta.isBlank()){//verifica se o planeta nao é nulo e se nao é vazio
            this.planeta = planeta;
        }
    }

    // Gestão de habitantes

    public boolean adicionarHabitante(Habitante habitante){

        if (habitante == null || habitantes.contains(habitante)){//verifica se o habitante é nulo ou se ja existe na lista de habitantes da colónia
            return false;
        }

        // O habitante não pode pertencer a outra colónia
        if (habitante.getColonia() != null){
            return false;
        }

        habitantes.add(habitante);
        habitante.setColonia(this);

        return true;
    }

    public boolean removerHabitante(Habitante habitante){

        if (habitante == null || !habitantes.contains(habitante)){//verifica se o habitante é nulo ou se nao existe na lista de habitantes da colónia
            return false;
        }

        // Retirar o habitante das equipas das missões
        // e guardar as participações no histórico
        for (Missao missao : habitante.getMissoes()){//percorre todas as missões do habitante
            missao.removerParticipante(habitante);
        }

        // Retirar o habitante da colónia
        habitantes.remove(habitante);
        habitante.setColonia(null);
        return true;
    }

    // Gestão de gestores

    public boolean adicionarGestor(GestorColonia gestor){

        if (gestor == null || !gestores.isEmpty()){//verifica se o gestor é nulo ou se ja existe um gestor na lista de gestores da colónia
            return false;
        }

        // Verifica se o gestor já está nesta colónia ou se já pertence a outra colónia
        if (gestores.contains(gestor) || gestor.getColonia() != null){
            return false;
        }

        gestores.add(gestor);
        gestor.setColonia(this);
        return true;
    }

    public boolean removerGestor(GestorColonia gestor){

        if (gestor == null || !gestores.contains(gestor)){//verifica se o gestor é nulo ou se nao existe na lista de gestores da colónia
            return false;
        }

        int missoesConcluidas = 0;

        for (Missao missao : missoes){//percorre todas as missões 

            if (missao.getGestorResponsavel() == gestor){// Verificar as missões supervisionadas pelo gestor

                if (missao.getEstado() != EstadoMissao.CONCLUIDA){// Não permite remover se ainda tiver missões por concluir
                    return false;
                }
                missoesConcluidas++;
            }
        }

        // Guardar o histórico de missões supervisionadas
        gestor.guardarMissoesSupervisionadasHistorico(missoesConcluidas);

        // Remover o gestor da colónia
        gestores.remove(gestor);
        gestor.setColonia(null);
        return true;
    }

    // Gestão de missões

    public boolean adicionarMissao(Missao missao){

        if (missao == null || missoes.contains(missao)){//verifica se a missão é nula ou se ja existe na lista de missões da colónia
            return false;
        }

        if (missao.getGestorResponsavel() == null){// A missão tem de ter um gestor responsável
            return false;
        }

        
        if (missao.getGestorResponsavel().getColonia() != this){// Verifica se o gestor responsável pela missão não pertence a esta colónia
            return false;
        }

        for (Missao existente : missoes){

            // Verifica se já existe uma missão com a mesma designação (ignorando maiúsculas/minúsculas e espaços em branco das extremidades)
            if (existente.getDesignacao() != null && missao.getDesignacao() != null &&
                existente.getDesignacao().trim().equalsIgnoreCase(missao.getDesignacao().trim())){

                return false;
            }
        }

        missoes.add(missao);
        return true;
    }

    public boolean removerMissao(Missao missao){

        if (missao == null || !missoes.contains(missao)){
            return false;
        }

        // Não permite apagar missões que tenham descobertas registadas
        if (!missao.getDescobertas().isEmpty()){
            return false;
        }

        for (Habitante habitante : missao.getEquipaParticipante()){//percorre todos os habitantes da missão
            missao.removerParticipante(habitante, false);//remove o habitante da missão sem guardar a participação no histórico
        }

        missoes.remove(missao);

        return true;
    }

    // Estatísticas

    public int calcularMissoesConcluidas(){

        int total = 0;
        for (Missao missao : missoes){//percorre todas as missões da colónia, caso concluida incrementa o total de missões concluidas

            if (missao.getEstado() == EstadoMissao.CONCLUIDA){
                total++;
            }
        }
        return total;
    }

    // ToString

    @Override
    public String toString(){//sobrescreve o metodo toString para retornar uma string com as informações da colónia

        return "Colónia [ID=" + id +
                ", Nome=" + nome +
                ", Planeta=" + planeta +
                ", Habitantes=" + habitantes.size() +
                ", Gestores=" + gestores.size() +
                ", Missões=" + missoes.size() +
                ", Missões Concluídas=" + calcularMissoesConcluidas() + "]";
    }
}
