package negocio;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Fachada do back-end: guarda todo o estado do sistema e aplica as regras de negocio
 * (unicidade, permissoes, integridade). A interface so comunica com esta classe.
 * Todo o objeto e serializavel, o que permite gravar o estado completo em ficheiro.
 */
public class SistemaColonias implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String ADMIN_EMAIL_INICIAL = "admin@colonias.pt";
    public static final String ADMIN_PASSWORD_INICIAL = "admin123";

    private static final String CH_ADMIN = "administrador";
    private static final String CH_GESTOR = "gestor";
    private static final String CH_HABITANTE = "habitante";
    private static final String CH_COLONIA = "colonia";
    private static final String CH_MISSAO = "missao";
    private static final String CH_DESCOBERTA = "descoberta";

    private final List<Administrador> administradores = new ArrayList<>();
    private final List<GestorColonia> gestores = new ArrayList<>();
    private final List<Habitante> habitantes = new ArrayList<>();
    private final List<Colonia> colonias = new ArrayList<>();
    private final List<Missao> missoes = new ArrayList<>();
    private final List<Descoberta> descobertas = new ArrayList<>();
    private final Map<String, Integer> contadores = new HashMap<>();

    /** Cria um sistema novo com a conta inicial de administrador. */
    public SistemaColonias() {
        try {
            criarAdministrador("Administrador", ADMIN_EMAIL_INICIAL, ADMIN_PASSWORD_INICIAL);
        } catch (NegocioException e) {
            throw new IllegalStateException("Dados iniciais inválidos", e);
        }
    }

    // ------------------------------------------------------------------ identificadores

    /** Proximo id livre (so e "consumido" depois de a criacao ter sucesso). */
    private int proximoId(String chave) {
        Integer atual = contadores.get(chave);
        return (atual == null ? 0 : atual) + 1;
    }

    private void consumirId(String chave, int id) {
        contadores.put(chave, id);
    }

    // ------------------------------------------------------------------ autenticacao

    public Utilizador autenticar(String email, String password) throws AutenticacaoException {
        String procurado = email == null ? "" : email.trim().toLowerCase();
        for (Utilizador u : todosUtilizadores()) {
            if (u.getEmail().equals(procurado) && u.verificarPassword(password)) {
                return u;
            }
        }
        throw new AutenticacaoException("Email ou password incorretos.");
    }

    public void alterarPassword(Utilizador utilizador, String atual, String nova)
            throws NegocioException {
        if (!utilizador.verificarPassword(atual)) {
            throw new AutenticacaoException("A password atual está incorreta.");
        }
        utilizador.definirPassword(nova);
    }

    private List<Utilizador> todosUtilizadores() {
        List<Utilizador> todos = new ArrayList<>();
        todos.addAll(administradores);
        todos.addAll(gestores);
        todos.addAll(habitantes);
        return todos;
    }

    private void garantirEmailLivre(String emailNormalizado, Utilizador ignorar)
            throws DuplicadoException {
        for (Utilizador u : todosUtilizadores()) {
            if (u != ignorar && u.getEmail().equals(emailNormalizado)) {
                throw new DuplicadoException("Já existe um utilizador com o email " + emailNormalizado + ".");
            }
        }
    }

    // ------------------------------------------------------------------ administradores

    public Administrador criarAdministrador(String nome, String email, String password)
            throws NegocioException {
        String emailNorm = Validacao.email(email);
        garantirEmailLivre(emailNorm, null);
        int id = proximoId(CH_ADMIN);
        Administrador a = new Administrador(id, nome, emailNorm, password);
        administradores.add(a);
        consumirId(CH_ADMIN, id);
        return a;
    }

    // ------------------------------------------------------------------ colonias

    public Colonia criarColonia(String nome, String planeta) throws NegocioException {
        String nomeValido = Validacao.texto("Nome da colónia", nome);
        garantirNomeColoniaLivre(nomeValido, null);
        int id = proximoId(CH_COLONIA);
        Colonia c = new Colonia(id, nomeValido, planeta);
        colonias.add(c);
        consumirId(CH_COLONIA, id);
        return c;
    }

    public void editarColonia(Colonia colonia, String nome, String planeta)
            throws NegocioException {
        exigirExistente(colonias.contains(colonia), "Colónia");
        String nomeValido = Validacao.texto("Nome da colónia", nome);
        String planetaValido = Validacao.texto("Planeta", planeta);
        garantirNomeColoniaLivre(nomeValido, colonia);
        colonia.setNome(nomeValido);
        colonia.setPlaneta(planetaValido);
    }

    public void removerColonia(Colonia colonia) throws NegocioException {
        exigirExistente(colonias.contains(colonia), "Colónia");
        if (!colonia.getHabitantes().isEmpty() || !colonia.getGestores().isEmpty()
                || !colonia.getMissoes().isEmpty()) {
            throw new OperacaoInvalidaException(
                    "Só é possível remover colónias sem habitantes, gestores nem missões.");
        }
        colonias.remove(colonia);
    }

    private void garantirNomeColoniaLivre(String nome, Colonia ignorar) throws DuplicadoException {
        for (Colonia c : colonias) {
            if (c != ignorar && c.getNome().equalsIgnoreCase(nome)) {
                throw new DuplicadoException("Já existe uma colónia com o nome '" + nome + "'.");
            }
        }
    }

    // ------------------------------------------------------------------ habitantes

    public Habitante criarHabitante(TipoHabitante tipo, String nome, String email, String password,
                                    String profissao, Colonia colonia, String caracteristica)
            throws NegocioException {
        if (tipo == null) {
            throw new DadosInvalidosException("O tipo de habitante é obrigatório.");
        }
        exigirExistente(colonia != null && colonias.contains(colonia), "Colónia");
        String emailNorm = Validacao.email(email);
        garantirEmailLivre(emailNorm, null);
        int id = proximoId(CH_HABITANTE);
        Habitante h = tipo.criar(id, nome, emailNorm, password, profissao, colonia, caracteristica);
        habitantes.add(h);
        colonia.adicionarHabitante(h);
        consumirId(CH_HABITANTE, id);
        return h;
    }

    /** O habitante edita nome, email e profissao (as caracteristicas do tipo ficam fixas). */
    public void alterarDadosHabitante(Habitante habitante, String nome, String email,
                                      String profissao) throws NegocioException {
        exigirExistente(habitantes.contains(habitante), "Habitante");
        // Valida tudo antes de alterar, para nao ficar a meio em caso de erro.
        String nomeValido = Validacao.texto("Nome completo", nome);
        String emailNorm = Validacao.email(email);
        String profissaoValida = Validacao.texto("Profissão", profissao);
        garantirEmailLivre(emailNorm, habitante);
        habitante.setNome(nomeValido);
        habitante.setEmail(emailNorm);
        habitante.setProfissao(profissaoValida);
    }

    public void removerHabitante(Habitante habitante) throws NegocioException {
        exigirExistente(habitantes.contains(habitante), "Habitante");
        for (Missao m : habitante.getMissoes()) {
            if (m.getEstado() != EstadoMissao.CONCLUIDA) {
                throw new OperacaoInvalidaException(habitante.getNome()
                        + " participa na missão ativa '" + m.getDesignacao() + "'. Remova-o da equipa primeiro.");
            }
        }
        habitante.getColonia().removerHabitante(habitante);
        habitantes.remove(habitante);
    }

    // ------------------------------------------------------------------ gestores

    public GestorColonia criarGestor(String nome, String email, String password, Colonia colonia)
            throws NegocioException {
        exigirExistente(colonia != null && colonias.contains(colonia), "Colónia");
        String emailNorm = Validacao.email(email);
        garantirEmailLivre(emailNorm, null);
        int id = proximoId(CH_GESTOR);
        GestorColonia g = new GestorColonia(id, nome, emailNorm, password, colonia);
        gestores.add(g);
        colonia.adicionarGestor(g);
        consumirId(CH_GESTOR, id);
        return g;
    }

    public void removerGestor(GestorColonia gestor) throws NegocioException {
        exigirExistente(gestores.contains(gestor), "Gestor");
        if (gestor.getNumeroMissoesAtivas() > 0) {
            throw new OperacaoInvalidaException(
                    "O gestor ainda supervisiona missões que não estão concluídas.");
        }
        gestor.getColonia().removerGestor(gestor);
        gestores.remove(gestor);
    }

    // ------------------------------------------------------------------ missoes

    public Missao criarMissao(GestorColonia gestor, String designacao, String objetivo)
            throws NegocioException {
        exigirExistente(gestores.contains(gestor), "Gestor");
        String designacaoValida = Validacao.texto("Designação", designacao);
        Colonia colonia = gestor.getColonia();
        for (Missao m : colonia.getMissoes()) {
            if (m.getDesignacao().equalsIgnoreCase(designacaoValida)) {
                throw new DuplicadoException(
                        "Já existe uma missão '" + designacaoValida + "' nesta colónia.");
            }
        }
        int id = proximoId(CH_MISSAO);
        Missao missao = new Missao(id, designacaoValida, objetivo, colonia, gestor);
        missoes.add(missao);
        colonia.adicionarMissao(missao);
        gestor.adicionarMissao(missao);
        consumirId(CH_MISSAO, id);
        return missao;
    }

    public void adicionarParticipante(GestorColonia gestor, Missao missao, Habitante habitante)
            throws NegocioException {
        exigirResponsavel(gestor, missao);
        exigirExistente(habitantes.contains(habitante), "Habitante");
        missao.adicionarParticipante(habitante);
    }

    public void removerParticipante(GestorColonia gestor, Missao missao, Habitante habitante)
            throws NegocioException {
        exigirResponsavel(gestor, missao);
        missao.removerParticipante(habitante);
    }

    /** Planeada -> Em curso -> Concluida. */
    public void avancarEstado(GestorColonia gestor, Missao missao) throws NegocioException {
        exigirResponsavel(gestor, missao);
        missao.avancarEstado();
    }

    /** So missoes planeadas podem ser removidas. */
    public void removerMissao(GestorColonia gestor, Missao missao) throws NegocioException {
        exigirResponsavel(gestor, missao);
        if (missao.getEstado() != EstadoMissao.PLANEADA) {
            throw new OperacaoInvalidaException("Só é possível remover missões planeadas.");
        }
        missao.libertarEquipa();
        missao.getColonia().removerMissao(missao);
        gestor.removerMissao(missao);
        missoes.remove(missao);
    }

    public Descoberta registarDescoberta(GestorColonia gestor, Missao missao, Habitante habitante,
                                         TipoDescoberta tipo, LocalDate data, String descricao)
            throws NegocioException {
        exigirResponsavel(gestor, missao);
        Descoberta d = missao.criarDescoberta(() -> proximoId(CH_DESCOBERTA),
                habitante, tipo, data, descricao);
        descobertas.add(d);
        consumirId(CH_DESCOBERTA, d.getId());
        return d;
    }

    private void exigirResponsavel(GestorColonia gestor, Missao missao) throws NegocioException {
        exigirExistente(missao != null && missoes.contains(missao), "Missão");
        if (missao.getGestor() != gestor) {
            throw new OperacaoInvalidaException("Só o gestor responsável pode alterar esta missão.");
        }
    }

    private void exigirExistente(boolean existe, String entidade) throws EntidadeNaoEncontradaException {
        if (!existe) {
            throw new EntidadeNaoEncontradaException(entidade + " inexistente no sistema.");
        }
    }

    // ------------------------------------------------------------------ consultas

    public List<Administrador> getAdministradores() {
        return Collections.unmodifiableList(administradores);
    }

    public List<GestorColonia> getGestores() {
        return Collections.unmodifiableList(gestores);
    }

    public List<Habitante> getHabitantes() {
        return Collections.unmodifiableList(habitantes);
    }

    public List<Colonia> getColonias() {
        return Collections.unmodifiableList(colonias);
    }

    public List<Missao> getMissoes() {
        return Collections.unmodifiableList(missoes);
    }

    public List<Descoberta> getDescobertas() {
        return Collections.unmodifiableList(descobertas);
    }

    public int contarMissoes(EstadoMissao estado) {
        int n = 0;
        for (Missao m : missoes) {
            if (m.getEstado() == estado) {
                n++;
            }
        }
        return n;
    }

    public Colonia buscarColonia(int id) throws EntidadeNaoEncontradaException {
        for (Colonia c : colonias) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntidadeNaoEncontradaException("Colónia #" + id + " inexistente.");
    }

    public Habitante buscarHabitante(int id) throws EntidadeNaoEncontradaException {
        for (Habitante h : habitantes) {
            if (h.getId() == id) {
                return h;
            }
        }
        throw new EntidadeNaoEncontradaException("Habitante #" + id + " inexistente.");
    }

    public Missao buscarMissao(int id) throws EntidadeNaoEncontradaException {
        for (Missao m : missoes) {
            if (m.getId() == id) {
                return m;
            }
        }
        throw new EntidadeNaoEncontradaException("Missão #" + id + " inexistente.");
    }
}
