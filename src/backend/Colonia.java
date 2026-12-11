
package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Colonia implements Serializable {

    private static int totalId = 0;
    private int id;
    private String nome;
    private String planeta;

    private List<Habitante> habitantes;
    private List<GestorColonia> gestores;
    private List<Missao> missoes;

    // Construtor

    public Colonia(String nome, String planeta) {

        totalId++;
        this.id = totalId;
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
        return new ArrayList<>(habitantes);
    }

    public List<GestorColonia> getGestores(){
        return new ArrayList<>(gestores);
    }

    public List<Missao> getMissoes(){
        return new ArrayList<>(missoes);
    }

    static int getTotalId(){
    return totalId;
    }
    // Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPlaneta(String planeta) {
        this.planeta = planeta;
    }
    
    static void setTotalId(int totalId){
    Colonia.totalId = totalId;
    }

    // Gestão de habitantes

    public boolean adicionarHabitante(Habitante habitante) {

        if (habitante == null) {
            return false;
        }

        if (habitantes.contains(habitante)) {
            return false;
        }

        if (habitante.getColonia() != null) {
            return false;
        }

        habitantes.add(habitante);
        habitante.setColonia(this);

        return true;
    }

    public boolean removerHabitante(Habitante habitante) {

        if (habitante == null || !habitantes.contains(habitante)) {
            return false;
        }

        habitantes.remove(habitante);
        habitante.setColonia(null);

        return true;
    }

    // Gestão de gestores

    public boolean adicionarGestor(GestorColonia gestor) {

        if (gestor == null || gestores.contains(gestor)) {
            return false;
        }

        if (gestor.getColonia() != null) {
            return false;
        }

        gestores.add(gestor);
        gestor.setColonia(this);

        return true;
    }

    public boolean removerGestor(GestorColonia gestor) {

        if (gestor == null || !gestores.contains(gestor)) {
            return false;
        }

        gestores.remove(gestor);
        gestor.setColonia(null);

        return true;
    }

    // Gestão de missões

    public boolean adicionarMissao(Missao missao) {

        if (missao == null || missoes.contains(missao)) {
            return false;
        }

        missoes.add(missao);

        return true;
    }

    public boolean removerMissao(Missao missao) {

        if (missao == null || !missoes.contains(missao)) {
            return false;
        }

        missoes.remove(missao);

        return true;
    }

    // Estatísticas

    public int calcularMissoesConcluidas() {

        int total = 0;

        for (Missao missao : missoes) {

            if (missao.getEstado() == EstadoMissao.CONCLUIDA) {
                total++;
            }
        }

        return total;
    }

    // ToString

    @Override
    public String toString() {

        return "Colónia [ID=" + id +
                ", Nome=" + nome +
                ", Planeta=" + planeta +
                ", Habitantes=" + habitantes.size() +
                ", Gestores=" + gestores.size() +
                ", Missões=" + missoes.size() +
                ", Missões Concluídas=" + calcularMissoesConcluidas() + "]";
    }
}
