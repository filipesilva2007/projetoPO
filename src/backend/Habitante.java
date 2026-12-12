package backend;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitante extends Utilizador {

    private static int totalIdHabitante = 0;
    private int idHabitante;
    private String profissao;
    private Colonia colonia;
    private List<Missao> missoes;

    public Habitante(String nome, String email, String password, String profissao) {
        super(nome, email, password);
        totalIdHabitante++;
        this.idHabitante = totalIdHabitante;
        this.profissao = profissao;
        this.missoes = new ArrayList<>();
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

    public List<Missao> getMissoes(){
        return new ArrayList<>(missoes);
    }
    // Setters
    static int getTotalIdHabitante(){
    return totalIdHabitante;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }
    
    static void setTotalIdHabitante(int totalIdHabitante) {
    Habitante.totalIdHabitante = totalIdHabitante;
    }

    // Gestão de missões

    public void adicionarMissao(Missao missao) {
        if (missao != null && !missoes.contains(missao)) {
            missoes.add(missao);
        }
    }

    public void removerMissao(Missao missao) {
        missoes.remove(missao);
    }

    // Estatísticas

    public int calcularNumeroMissoes() {
        int total = 0;

        for (Missao missao : missoes) {
            if (missao.getEstado() == EstadoMissao.CONCLUIDA) {
                total++;
            }
        }

        return total;
    }

    public int calcularNumeroDescobertas() {
        int total = 0;

        for (Missao missao : missoes) {
            for (Descoberta descoberta : missao.getDescobertas()) {
                if (descoberta.getHabitanteResponsavel().equals(this)) {
                    total++;
                }
            }
        }

        return total;
    }
}
