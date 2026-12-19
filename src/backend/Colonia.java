
package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Colonia implements Serializable {

    private static final long serialVersionUID = 1L;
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

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPlaneta() {
        return planeta;
    }

    public List<Habitante> getHabitantes() {
        return new ArrayList<>(habitantes);
    }

    public List<GestorColonia> getGestores() {
        return new ArrayList<>(gestores);
    }

    public List<Missao> getMissoes() {
        return new ArrayList<>(missoes);
    }

    // Contador de IDs

    static int getTotalId() {
        return totalId;
    }

    static void setTotalId(int totalId) {
        Colonia.totalId = totalId;
    }

    // Setters

    public void setNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        }
    }

    public void setPlaneta(String planeta) {
        if (planeta != null && !planeta.isBlank()) {
            this.planeta = planeta;
        }
    }

    // Gestão de habitantes

    public boolean adicionarHabitante(Habitante habitante) {

        if (habitante == null || habitantes.contains(habitante)) {
            return false;
        }

        // O habitante não pode pertencer a outra colónia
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

        // Retirar o habitante das equipas das missões
        // e guardar as participações no histórico
        for (Missao missao : habitante.getMissoes()) {
            missao.removerParticipante(habitante);
        }

        // Retirar o habitante da colónia
        habitantes.remove(habitante);
        habitante.setColonia(null);

        return true;
    }

    // Gestão de gestores

    public boolean adicionarGestor(GestorColonia gestor) {

        if (gestor == null || !gestores.isEmpty()) {
            return false;
        }

        // O gestor não pode pertencer a outra colónia
        if (gestores.contains(gestor) || gestor.getColonia() != null) {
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

        int missoesConcluidas = 0;

        // Verificar as missões supervisionadas pelo gestor
        for (Missao missao : missoes) {

            if (missao.getGestorResponsavel() == gestor) {

                // Não permite sair se ainda tiver missões por concluir
                if (missao.getEstado() != EstadoMissao.CONCLUIDA) {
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

    public boolean adicionarMissao(Missao missao) {

        if (missao == null || missoes.contains(missao)) {
            return false;
        }

        // A missão tem de ter um gestor responsável
        if (missao.getGestorResponsavel() == null) {
            return false;
        }

        // O gestor tem de pertencer a esta colónia
        if (missao.getGestorResponsavel().getColonia() != this) {
            return false;
        }

        for (Missao existente : missoes) {

            if (existente.getDesignacao() != null &&
                missao.getDesignacao() != null &&
                existente.getDesignacao().trim().equalsIgnoreCase(missao.getDesignacao().trim())) {

                return false;
            }
        }

        missoes.add(missao);

        return true;
    }

    public boolean removerMissao(Missao missao) {

        if (missao == null || !missoes.contains(missao)) {
            return false;
        }

        // Não permite apagar missões que tenham descobertas registadas
        if (!missao.getDescobertas().isEmpty()) {
            return false;
        }

        // Retirar os participantes sem guardar a participação no histórico
        for (Habitante habitante : missao.getEquipaParticipante()) {
            missao.removerParticipante(habitante, false);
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
