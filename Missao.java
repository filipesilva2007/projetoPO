import java.util.ArrayList;
import java.util.List;

public class Missao {
    private static int totalIdMissao = 0;
    private int idMissao;
    private String designacao;
    private String objetivo;
    private List<Habitante> equipaParticipante;// Lista de habitantes que participam na missão
    private GestorColonia gestorResponsavel;
    private String estado; // "planeada", "em curso", "concluída"

    // Construtor
    public Missao(String designacao, String objetivo, GestorColonia gestorResponsavel) {
        totalIdMissao++;
        this.idMissao = totalIdMissao;
        this.designacao = designacao;
        this.objetivo = objetivo;
        this.gestorResponsavel = gestorResponsavel;
        this.equipaParticipante = new ArrayList<>();
        this.estado = "planeada"; // Estado padrão quando é criada uma nova missao 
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
        return equipaParticipante;
    }

    public GestorColonia getGestorResponsavel() {
        return gestorResponsavel;
    }

    public String getEstado() {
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
        this.gestorResponsavel = gestorResponsavel;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Métodos úteis de gestão da missão
    
    public void adicionarParticipante(Habitante habitante) { // feito pelo chat tentar simplificar o maximo o metodo de adicionar um habitante sem este ser repetido na lista de participantes da missão
        if (!equipaParticipante.contains(habitante)) {
            equipaParticipante.add(habitante);
            System.out.println("Habitante adicionado à missão com sucesso!");
        } else {
            System.out.println("Este habitante já faz parte da equipa desta missão.");
        }
    }

    public boolean removerParticipante(Habitante habitante) { // true é sucesso e false é falha na remoção do habitante da missão podia n tar inscrito na missao sequer e assim ja temos um retorno logico
        boolean removed = equipaParticipante.remove(habitante);// mantivemos a funcao como booelan para usar o valor logico dela para depois poder usar isso para outras funcoes que dependam do sucesso ou falha da remocao do habitante da missao
        if (removed) {
            System.out.println("Habitante removido da missão com sucesso!");
        } else {
            System.out.println("Este habitante não faz parte da equipa desta missão.");
        }
        return removed;
    }

    @Override
    public String toString() {
        return "Missão [ID=" + idMissao + 
               ", Designação=" + designacao + 
               ", Objetivo=" + objetivo + 
               ", Estado=" + estado + 
               ", Gestor=" + (gestorResponsavel.getNome()) + 
               ", Nº Participantes=" + equipaParticipante.size() + "]";
    }
}