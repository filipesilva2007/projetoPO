package negocio;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.IntSupplier;

/**
 * Missao de exploracao. Guarda as suas proprias regras de funcionamento:
 * ciclo de vida (planeada -> em curso -> concluida), gestao da equipa e registo de descobertas.
 */
public class Missao implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String designacao;
    private final String objetivo;
    private final Colonia colonia;
    private final GestorColonia gestor;
    private final List<Habitante> equipa = new ArrayList<>();
    private final List<Descoberta> descobertas = new ArrayList<>();
    private EstadoMissao estado = EstadoMissao.PLANEADA;

    Missao(int id, String designacao, String objetivo, Colonia colonia, GestorColonia gestor)
            throws DadosInvalidosException {
        if (colonia == null || gestor == null) {
            throw new DadosInvalidosException("A missão precisa de uma colónia e de um gestor.");
        }
        if (gestor.getColonia() != colonia) {
            throw new DadosInvalidosException("O gestor não pertence à colónia da missão.");
        }
        this.id = id;
        this.designacao = Validacao.texto("Designação", designacao);
        this.objetivo = Validacao.texto("Objetivo", objetivo);
        this.colonia = colonia;
        this.gestor = gestor;
    }

    public int getId() {
        return id;
    }

    public String getDesignacao() {
        return designacao;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public Colonia getColonia() {
        return colonia;
    }

    public GestorColonia getGestor() {
        return gestor;
    }

    public EstadoMissao getEstado() {
        return estado;
    }

    public List<Habitante> getEquipa() {
        return Collections.unmodifiableList(equipa);
    }

    public List<Descoberta> getDescobertas() {
        return Collections.unmodifiableList(descobertas);
    }

    public int getNumeroDescobertas() {
        return descobertas.size();
    }

    public boolean temParticipante(Habitante h) {
        return equipa.contains(h);
    }

    public List<Descoberta> getDescobertasDe(Habitante h) {
        List<Descoberta> resultado = new ArrayList<>();
        for (Descoberta d : descobertas) {
            if (d.getHabitante() == h) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    // ---- Operacoes (chamadas pelo SistemaColonias, que verifica quem as pede) ----

    void adicionarParticipante(Habitante h) throws NegocioException {
        if (estado == EstadoMissao.CONCLUIDA) {
            throw new OperacaoInvalidaException("Não é possível alterar a equipa de uma missão concluída.");
        }
        if (h.getColonia() != colonia) {
            throw new OperacaoInvalidaException(
                    h.getNome() + " pertence a outra colónia e não pode participar nesta missão.");
        }
        if (equipa.contains(h)) {
            throw new DuplicadoException(h.getNome() + " já faz parte da equipa desta missão.");
        }
        equipa.add(h);
        h.registarMissao(this);
    }

    void removerParticipante(Habitante h) throws NegocioException {
        if (estado == EstadoMissao.CONCLUIDA) {
            throw new OperacaoInvalidaException("Não é possível alterar a equipa de uma missão concluída.");
        }
        if (!equipa.contains(h)) {
            throw new EntidadeNaoEncontradaException(h.getNome() + " não faz parte da equipa desta missão.");
        }
        if (!getDescobertasDe(h).isEmpty()) {
            throw new OperacaoInvalidaException(
                    h.getNome() + " já registou descobertas nesta missão e não pode ser removido.");
        }
        if (estado == EstadoMissao.EM_CURSO && equipa.size() == 1) {
            throw new OperacaoInvalidaException("Uma missão em curso tem de ter pelo menos um participante.");
        }
        equipa.remove(h);
        h.removerMissao(this);
    }

    /** Planeada -> Em curso -> Concluida. */
    void avancarEstado() throws OperacaoInvalidaException {
        switch (estado) {
            case PLANEADA:
                if (equipa.isEmpty()) {
                    throw new OperacaoInvalidaException(
                            "Adicione pelo menos um participante antes de iniciar a missão.");
                }
                estado = EstadoMissao.EM_CURSO;
                break;
            case EM_CURSO:
                estado = EstadoMissao.CONCLUIDA;
                break;
            default:
                throw new OperacaoInvalidaException("A missão já está concluída.");
        }
    }

    /**
     * Valida e regista uma descoberta. O identificador so e pedido depois de todas as
     * validacoes passarem, para nao haver "buracos" na numeracao.
     */
    Descoberta criarDescoberta(IntSupplier geradorId, Habitante h, TipoDescoberta tipo,
                               LocalDate data, String descricao) throws NegocioException {
        if (estado != EstadoMissao.EM_CURSO) {
            throw new OperacaoInvalidaException("Só é possível registar descobertas em missões em curso.");
        }
        if (h == null || !equipa.contains(h)) {
            throw new OperacaoInvalidaException("O habitante responsável tem de fazer parte da equipa.");
        }
        if (tipo == null) {
            throw new DadosInvalidosException("O tipo de descoberta é obrigatório.");
        }
        if (data == null) {
            throw new DadosInvalidosException("A data da descoberta é obrigatória.");
        }
        if (data.isAfter(LocalDate.now())) {
            throw new DadosInvalidosException("A data da descoberta não pode ser futura.");
        }
        String desc = Validacao.texto("Descrição", descricao);
        for (Descoberta d : descobertas) {
            if (d.equivale(h, tipo, data, desc)) {
                throw new DuplicadoException("Já existe uma descoberta idêntica registada nesta missão.");
            }
        }
        Descoberta nova = new Descoberta(geradorId.getAsInt(), this, h, tipo, data, desc);
        descobertas.add(nova);
        h.registarDescoberta(nova);
        return nova;
    }

    /** Desliga a equipa da missao (usado quando uma missao planeada e removida). */
    void libertarEquipa() {
        for (Habitante h : equipa) {
            h.removerMissao(this);
        }
        equipa.clear();
    }

    @Override
    public String toString() {
        return "Missão #" + id + " - " + designacao + " [" + estado + "]";
    }
}
