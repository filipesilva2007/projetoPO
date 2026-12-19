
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
    private List<Missao> historicoParticipacoes;

    // Construtor

    public Habitante(String nome, String email, String password, String profissao) {

        super(nome, email, password);

        this.profissao = profissao;
        this.missoes = new ArrayList<>();
        this.historicoParticipacoes = new ArrayList<>();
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

    public List<Missao> getHistoricoParticipacoes() {
        inicializarHistorico();
        return new ArrayList<>(historicoParticipacoes);
    }

    // Compatibilidade com ficheiros guardados antes da criação do histórico
    private void inicializarHistorico() {
        if (historicoParticipacoes == null) {
            historicoParticipacoes = new ArrayList<>();
        }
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

        inicializarHistorico();

        if (missao != null && !missoes.contains(missao)) {
            // Se voltar a participar numa missão, deixa de estar apenas no histórico
            historicoParticipacoes.remove(missao);
            missoes.add(missao);
        }
    }

    public void removerMissao(Missao missao) {

        if (missao != null) {
            missoes.remove(missao);
        }
    }

    public void guardarParticipacaoHistorica(Missao missao) {

        inicializarHistorico();

        if (missao != null && !historicoParticipacoes.contains(missao)) {
            historicoParticipacoes.add(missao);
        }
    }

    // Estatísticas

    public int calcularNumeroMissoes() {

        inicializarHistorico();
        int total = 0;
        List<Missao> todasMissoes = new ArrayList<>(missoes);

        for (Missao missao : historicoParticipacoes) {
            if (!todasMissoes.contains(missao)) {
                todasMissoes.add(missao);
            }
        }

        for (Missao missao : todasMissoes) {
            if (missao.getEstado() == EstadoMissao.CONCLUIDA) {
                total++;
            }
        }

        return total;
    }

    public int calcularNumeroDescobertas() {

        inicializarHistorico();
        int total = 0;
        List<Missao> todasMissoes = new ArrayList<>(missoes);

        for (Missao missao : historicoParticipacoes) {
            if (!todasMissoes.contains(missao)) {
                todasMissoes.add(missao);
            }
        }

        for (Missao missao : todasMissoes) {
            for (Descoberta descoberta : missao.getDescobertas()) {
                if (descoberta.getHabitanteResponsavel() == this) {
                    total++;
                }
            }
        }

        return total;
    }

}
