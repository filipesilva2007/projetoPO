package negocio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Responsavel pelas missoes de uma colonia. */
public class GestorColonia extends Utilizador {
    private static final long serialVersionUID = 1L;

    private final Colonia colonia;
    private final List<Missao> missoes = new ArrayList<>();

    GestorColonia(int id, String nome, String email, String password, Colonia colonia)
            throws DadosInvalidosException {
        super(id, nome, email, password);
        if (colonia == null) {
            throw new DadosInvalidosException("O gestor tem de estar associado a uma colónia.");
        }
        this.colonia = colonia;
    }

    @Override
    public String getPerfil() {
        return "Gestor de Colónia";
    }

    public Colonia getColonia() {
        return colonia;
    }

    public List<Missao> getMissoes() {
        return Collections.unmodifiableList(missoes);
    }

    /** Total de missoes sob a sua responsabilidade (qualquer estado). */
    public int getNumeroMissoesSupervisionadas() {
        return missoes.size();
    }

    /** Missoes ainda nao concluidas. */
    public int getNumeroMissoesAtivas() {
        int n = 0;
        for (Missao m : missoes) {
            if (m.getEstado() != EstadoMissao.CONCLUIDA) {
                n++;
            }
        }
        return n;
    }

    void adicionarMissao(Missao missao) {
        missoes.add(missao);
    }

    void removerMissao(Missao missao) {
        missoes.remove(missao);
    }
}
