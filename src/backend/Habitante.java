
package backend;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitante extends Utilizador {

    private static final long serialVersionUID = 1L;
    private static int totalIdHabitante = 0;

    private int idHabitante;
    private String profissao;
    private Colonia colonia;
    private List<Missao> missoes;

    // Construtor

    public Habitante(String nome, String email, String password, String profissao) {

        super(nome, email, password);

        this.profissao = profissao;
        this.missoes = new ArrayList<>();
    }

    // Getters

    public int getIdHabitante() {
        return idHabitante;
    }

    public String getProfissao() {
        return profissao;
    }

    public Colonia getColonia() {
        return colonia;
    }

    public List<Missao> getMissoes() {
        return new ArrayList<>(missoes);
    }

    // Contador de IDs

    static int getTotalIdHabitante() {
        return totalIdHabitante;
    }

    static void setTotalIdHabitante(int total) {
        totalIdHabitante = total;
    }

    // Setters

    public void setProfissao(String profissao) {

        if (profissao != null && !profissao.isBlank()) {
            this.profissao = profissao;
        }
    }

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }


    void atribuirId() {

        if (idHabitante == 0) {
            totalIdHabitante++;
            idHabitante = totalIdHabitante;
        }
    }

    // Gestão de missões

    public void adicionarMissao(Missao missao) {

        if (missao != null && !missoes.contains(missao)) {
            missoes.add(missao);
        }
    }

    public void removerMissao(Missao missao) {

        if (missao != null) {
            missoes.remove(missao);
        }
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

                // Verificar se existe responsável e se é este habitante
                if (descoberta.getHabitanteResponsavel() != null &&
                        descoberta.getHabitanteResponsavel().equals(this)) {
                    total++;
                }
            }
        }

        return total;
    }
}
