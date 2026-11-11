package negocio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Colonia humana num planeta: acolhe habitantes e gestores e realiza missoes. */
public class Colonia implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String planeta;
    private final List<Habitante> habitantes = new ArrayList<>();
    private final List<GestorColonia> gestores = new ArrayList<>();
    private final List<Missao> missoes = new ArrayList<>();

    Colonia(int id, String nome, String planeta) throws DadosInvalidosException {
        this.id = id;
        this.nome = Validacao.texto("Nome da colónia", nome);
        this.planeta = Validacao.texto("Planeta", planeta);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPlaneta() {
        return planeta;
    }

    void setNome(String nome) throws DadosInvalidosException {
        this.nome = Validacao.texto("Nome da colónia", nome);
    }

    void setPlaneta(String planeta) throws DadosInvalidosException {
        this.planeta = Validacao.texto("Planeta", planeta);
    }

    public List<Habitante> getHabitantes() {
        return Collections.unmodifiableList(habitantes);
    }

    public List<GestorColonia> getGestores() {
        return Collections.unmodifiableList(gestores);
    }

    public List<Missao> getMissoes() {
        return Collections.unmodifiableList(missoes);
    }

    public int getNumeroMissoes(EstadoMissao estado) {
        int n = 0;
        for (Missao m : missoes) {
            if (m.getEstado() == estado) {
                n++;
            }
        }
        return n;
    }

    public int getNumeroMissoesConcluidas() {
        return getNumeroMissoes(EstadoMissao.CONCLUIDA);
    }

    void adicionarHabitante(Habitante h) {
        habitantes.add(h);
    }

    void removerHabitante(Habitante h) {
        habitantes.remove(h);
    }

    void adicionarGestor(GestorColonia g) {
        gestores.add(g);
    }

    void removerGestor(GestorColonia g) {
        gestores.remove(g);
    }

    void adicionarMissao(Missao m) {
        missoes.add(m);
    }

    void removerMissao(Missao m) {
        missoes.remove(m);
    }

    @Override
    public String toString() {
        return "Colónia #" + id + " - " + nome + " (" + planeta + ")";
    }
}
