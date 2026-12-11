package backend;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
public class Missao implements Serializable{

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

    public String getDesignacao(){
        return designacao;
    }

    public String getObjetivo(){
        return objetivo;
    }

    public List<Habitante> getEquipaParticipante(){
        return new ArrayList<>(equipaParticipante);
    }

    public List<Descoberta> getDescobertas(){
        return new ArrayList<>(descobertas);
    }

    public GestorColonia getGestorResponsavel(){
        return gestorResponsavel;
    }

    public EstadoMissao getEstado(){
        return estado;
    }

    static int getTotalIdMissao(){
        return totalIdMissao;
    }

    // Setters

    static void setTotalIdMissao(int totalIdMissao){
        Missao.totalIdMissao = totalIdMissao;
    }
    public void setDesignacao(String designacao){
        this.designacao = designacao;
    }

    public void setObjetivo(String objetivo){
        this.objetivo = objetivo;
    }

    public void setGestorResponsavel(GestorColonia gestorResponsavel) {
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
        if (habitante.getColonia() == null || gestorResponsavel.getColonia() == null || habitante.getColonia() != gestorResponsavel.getColonia()) {
            return false;
        }

        equipaParticipante.add(habitante);
        habitante.adicionarMissao(this);
        return true;
    }

    public boolean removerParticipante(Habitante habitante) {

        if (habitante == null || !equipaParticipante.contains(habitante)) {
            return false;
        }

        equipaParticipante.remove(habitante);
        habitante.removerMissao(this);

        return true;
    }

    // Gestão de descobertas

    public boolean adicionarDescoberta(Descoberta descoberta) {

        if (descoberta == null || descobertas.contains(descoberta)) {
            return false;
        }
        if (descoberta.getMissaoAssociada() != this) {
            return false;
        }

        descobertas.add(descoberta);
        return true;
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
