
package backend;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Missao implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int totalIdMissao = 0;
    private int idMissao;
    private String designacao;
    private String objetivo;
    private List<Habitante> equipaParticipante;
    private List<Descoberta> descobertas;
    private GestorColonia gestorResponsavel;
    private EstadoMissao estado;

    // Construtor

    public Missao(String designacao, String objetivo, GestorColonia gestorResponsavel) {

        totalIdMissao++;
        this.idMissao = totalIdMissao;
        this.designacao = designacao;
        this.objetivo = objetivo;
        this.gestorResponsavel = gestorResponsavel;
        this.equipaParticipante = new ArrayList<>();
        this.descobertas = new ArrayList<>();
        this.estado = EstadoMissao.PLANEADA;
    }

    // Getters

    public int getIdMissao() {
        return idMissao;
    }

    public String getDesignacao() {
        return designacao;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public List<Habitante> getEquipaParticipante() {
        return new ArrayList<>(equipaParticipante);
    }

    public List<Descoberta> getDescobertas() {
        return new ArrayList<>(descobertas);
    }

    public GestorColonia getGestorResponsavel() {
        return gestorResponsavel;
    }

    public EstadoMissao getEstado() {
        return estado;
    }

    // Setters

    public void setDesignacao(String designacao) {
        this.designacao = designacao;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public void setGestorResponsavel(GestorColonia gestorResponsavel) {

        if (gestorResponsavel == null || gestorResponsavel.getColonia() == null) {
            return;
        }

        // Se já existir gestor, o novo tem de pertencer à mesma colónia
        if (this.gestorResponsavel != null &&
                this.gestorResponsavel.getColonia() != gestorResponsavel.getColonia()) {
            return;
        }

        // Verificar se todos os participantes pertencem à colónia do novo gestor
        for (Habitante habitante : equipaParticipante) {
            if (habitante.getColonia() != gestorResponsavel.getColonia()) {
                return;
            }
        }

        this.gestorResponsavel = gestorResponsavel;
    }

    // Alterar estado

    public void alterarEstado(EstadoMissao estado) {
        if (estado != null) {
            this.estado = estado;
        }
    }

    // Gestão de participantes

    public boolean adicionarParticipante(Habitante habitante) {

        if (habitante == null || equipaParticipante.contains(habitante)) {
            return false;
        }

        // A missão tem de ter um gestor responsável
        if (gestorResponsavel == null) {
            return false;
        }

        // O gestor tem de estar associado a uma colónia
        if (gestorResponsavel.getColonia() == null) {
            return false;
        }

        // O habitante tem de pertencer à mesma colónia do gestor
        if (habitante.getColonia() != gestorResponsavel.getColonia()) {
            return false;
        }

        equipaParticipante.add(habitante);
        habitante.adicionarMissao(this);

        return true;
    }

    public boolean removerParticipante(Habitante habitante) {
        return removerParticipante(habitante, true);
    }

    // Permite distinguir a saída de um participante da eliminação da missão
    boolean removerParticipante(Habitante habitante, boolean guardarHistorico) {

        if (habitante == null || !equipaParticipante.contains(habitante)) {
            return false;
        }

        equipaParticipante.remove(habitante);
        habitante.removerMissao(this);

        if (guardarHistorico) {
            habitante.guardarParticipacaoHistorica(this);
        }

        return true;
    }

    // Gestão de descobertas

    public boolean adicionarDescoberta(Descoberta descoberta) {

        if (descoberta == null || descobertas.contains(descoberta)) {
            return false;
        }

        // A descoberta tem de estar associada a esta missão
        if (descoberta.getMissaoAssociada() != this) {
            return false;
        }

        // A descoberta tem de ter um habitante responsável
        if (descoberta.getHabitanteResponsavel() == null) {
            return false;
        }

        // O responsável tem de participar na missão
        if (!equipaParticipante.contains(descoberta.getHabitanteResponsavel())) {
            return false;
        }

        if (estado != EstadoMissao.EM_CURSO) {
            return false;
        }

        descobertas.add(descoberta);

        return true;
    }

    // Contadores de IDs

    static int getTotalIdMissao() {
        return totalIdMissao;
    }

    static void setTotalIdMissao(int total) {
        totalIdMissao = total;
    }

    // toString

    @Override
    public String toString() {
        return "Missão [ID=" + idMissao +
                ", Designação=" + designacao +
                ", Objetivo=" + objetivo +
                ", Estado=" + estado +
                ", Gestor=" + (gestorResponsavel != null ?
                    gestorResponsavel.getNome() : "Sem gestor") +
                ", Nº Participantes=" + equipaParticipante.size() +
                ", Nº Descobertas=" + descobertas.size() + "]";
    }
}
