package negocio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Habitante de uma colonia (classe abstrata). As subclasses Cientista, Engenheiro e
 * Explorador acrescentam as caracteristicas especificas de cada tipo.
 * As estatisticas sao sempre calculadas a partir das missoes e descobertas associadas.
 */
public abstract class Habitante extends Utilizador {
    private static final long serialVersionUID = 1L;

    private String profissao;
    private final Colonia colonia;
    private final List<Missao> missoes = new ArrayList<>();
    private final List<Descoberta> descobertas = new ArrayList<>();

    Habitante(int id, String nome, String email, String password, String profissao,
              Colonia colonia) throws DadosInvalidosException {
        super(id, nome, email, password);
        this.profissao = Validacao.texto("Profissão", profissao);
        if (colonia == null) {
            throw new DadosInvalidosException("O habitante tem de pertencer a uma colónia.");
        }
        this.colonia = colonia;
    }

    public abstract TipoHabitante getTipo();

    /** Texto com a caracteristica especifica do tipo (ex.: "Área científica principal: Geologia"). */
    public abstract String getCaracteristicaEspecifica();

    @Override
    public String getPerfil() {
        return "Habitante";
    }

    public String getProfissao() {
        return profissao;
    }

    void setProfissao(String profissao) throws DadosInvalidosException {
        this.profissao = Validacao.texto("Profissão", profissao);
    }

    public Colonia getColonia() {
        return colonia;
    }

    public List<Missao> getMissoes() {
        return Collections.unmodifiableList(missoes);
    }

    public List<Descoberta> getDescobertas() {
        return Collections.unmodifiableList(descobertas);
    }

    // ---- Estatisticas (calculadas automaticamente) ----

    /** Missoes em que o habitante participa ou participou, em qualquer estado. */
    public int getNumeroMissoesParticipadas() {
        return missoes.size();
    }

    /** Missoes realizadas = missoes concluidas em que participou. */
    public int getNumeroMissoesRealizadas() {
        int n = 0;
        for (Missao m : missoes) {
            if (m.getEstado() == EstadoMissao.CONCLUIDA) {
                n++;
            }
        }
        return n;
    }

    public int getNumeroDescobertas() {
        return descobertas.size();
    }

    // ---- Ligacoes mantidas pela Missao (visibilidade de pacote) ----

    void registarMissao(Missao missao) {
        if (!missoes.contains(missao)) {
            missoes.add(missao);
        }
    }

    void removerMissao(Missao missao) {
        missoes.remove(missao);
    }

    void registarDescoberta(Descoberta descoberta) {
        descobertas.add(descoberta);
    }

    @Override
    public String toString() {
        return getTipo().getDescricao() + " #" + getId() + " - " + getNome();
    }
}
