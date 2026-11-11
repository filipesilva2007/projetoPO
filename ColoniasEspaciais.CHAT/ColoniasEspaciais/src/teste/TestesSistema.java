package teste;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

import negocio.AutenticacaoException;
import negocio.Colonia;
import negocio.DadosInvalidosException;
import negocio.Descoberta;
import negocio.DuplicadoException;
import negocio.EstadoMissao;
import negocio.GestorColonia;
import negocio.Habitante;
import negocio.Missao;
import negocio.NegocioException;
import negocio.OperacaoInvalidaException;
import negocio.Persistencia;
import negocio.PersistenciaException;
import negocio.SistemaColonias;
import negocio.TipoDescoberta;
import negocio.TipoHabitante;

/**
 * Testes automaticos do back-end, sem dependencias externas.
 * Executar: java -cp out teste.TestesSistema  (termina com codigo 1 se algum teste falhar)
 */
public class TestesSistema {
    /** Bloco de codigo que pode lancar excecoes. */
    private interface Acao {
        void executar() throws Exception;
    }

    private static int total = 0;
    private static int falhas = 0;

    public static void main(String[] args) throws Exception {
        testarAutenticacao();
        testarColonias();
        testarHabitantes();
        testarGestoresEMissoes();
        testarDescobertas();
        testarEstatisticas();
        testarRemocoes();
        testarPersistencia();

        System.out.println();
        System.out.println(total + " verificações, " + falhas + " falhas.");
        if (falhas > 0) {
            System.exit(1);
        }
    }

    // ------------------------------------------------------------------ utilitarios

    private static void verificar(String nome, boolean condicao) {
        total++;
        if (!condicao) {
            falhas++;
            System.out.println("FALHOU: " + nome);
        }
    }

    private static void verificarErro(String nome, Class<? extends Exception> esperada, Acao acao) {
        total++;
        try {
            acao.executar();
            falhas++;
            System.out.println("FALHOU (não lançou " + esperada.getSimpleName() + "): " + nome);
        } catch (Exception e) {
            if (!esperada.isInstance(e)) {
                falhas++;
                System.out.println("FALHOU (lançou " + e.getClass().getSimpleName() + " em vez de "
                        + esperada.getSimpleName() + "): " + nome);
            }
        }
    }

    /** Cenario base: 1 colonia, 1 gestor, 2 habitantes e uma missao ainda planeada. */
    private static class Cenario {
        final SistemaColonias s = new SistemaColonias();
        final Colonia marte;
        final GestorColonia gestor;
        final Habitante ana;
        final Habitante rui;
        final Missao missao;

        Cenario() throws NegocioException {
            marte = s.criarColonia("Nova Esperança", "Marte");
            gestor = s.criarGestor("Gil Gestor", "gil@colonias.pt", "segredo1", marte);
            ana = s.criarHabitante(TipoHabitante.CIENTISTA, "Ana Silva", "ana@colonias.pt",
                    "segredo1", "Geóloga", marte, "Geologia");
            rui = s.criarHabitante(TipoHabitante.EXPLORADOR, "Rui Costa", "rui@colonias.pt",
                    "segredo1", "Piloto", marte, null);
            missao = s.criarMissao(gestor, "Cratera Norte", "Recolher amostras");
        }
    }

    // ------------------------------------------------------------------ testes

    private static void testarAutenticacao() throws Exception {
        SistemaColonias s = new SistemaColonias();
        verificar("admin inicial autentica", s.autenticar(SistemaColonias.ADMIN_EMAIL_INICIAL,
                SistemaColonias.ADMIN_PASSWORD_INICIAL) != null);
        verificar("email não distingue maiúsculas", s.autenticar("ADMIN@colonias.pt",
                SistemaColonias.ADMIN_PASSWORD_INICIAL) != null);
        verificarErro("password errada", AutenticacaoException.class,
                () -> s.autenticar(SistemaColonias.ADMIN_EMAIL_INICIAL, "errada"));
        verificarErro("utilizador inexistente", AutenticacaoException.class,
                () -> s.autenticar("ninguem@x.pt", "qualquer1"));

        Cenario c = new Cenario();
        verificar("habitante autentica", c.s.autenticar("ana@colonias.pt", "segredo1") == c.ana);
        verificar("gestor autentica", c.s.autenticar("gil@colonias.pt", "segredo1") == c.gestor);
        c.s.alterarPassword(c.ana, "segredo1", "novaPass9");
        verificar("password alterada", c.s.autenticar("ana@colonias.pt", "novaPass9") == c.ana);
        verificarErro("alterar password com atual errada", AutenticacaoException.class,
                () -> c.s.alterarPassword(c.ana, "x", "outraPass9"));
        verificarErro("password nova curta", DadosInvalidosException.class,
                () -> c.s.alterarPassword(c.ana, "novaPass9", "123"));
    }

    private static void testarColonias() throws Exception {
        SistemaColonias s = new SistemaColonias();
        Colonia a = s.criarColonia("Aurora", "Marte");
        verificar("id da primeira colónia é 1", a.getId() == 1);
        verificarErro("colónia duplicada", DuplicadoException.class, () -> s.criarColonia("aurora", "Vénus"));
        verificarErro("nome vazio", DadosInvalidosException.class, () -> s.criarColonia("  ", "Marte"));
        verificarErro("planeta vazio", DadosInvalidosException.class, () -> s.criarColonia("Zeta", ""));
        Colonia b = s.criarColonia("Borealis", "Europa");
        verificar("falhas não gastam ids", b.getId() == 2);
        verificarErro("editar para nome já usado", DuplicadoException.class,
                () -> s.editarColonia(b, "AURORA", "Europa"));
        s.editarColonia(b, "Borealis II", "Titã");
        verificar("edição aplicada", b.getNome().equals("Borealis II") && b.getPlaneta().equals("Titã"));
        s.removerColonia(b);
        verificar("colónia removida", s.getColonias().size() == 1);
    }

    private static void testarHabitantes() throws Exception {
        Cenario c = new Cenario();
        verificar("cientista tem área", c.ana.getCaracteristicaEspecifica().contains("Geologia"));
        verificar("tipo do explorador", c.rui.getTipo() == TipoHabitante.EXPLORADOR);
        Habitante eng = c.s.criarHabitante(TipoHabitante.ENGENHEIRO, "Eva Lopes", "eva@colonias.pt",
                "segredo1", "Mecânica", c.marte, "Robótica");
        verificar("engenheiro tem especialidade", eng.getCaracteristicaEspecifica().contains("Robótica"));
        verificar("ids de habitantes sequenciais", c.ana.getId() == 1 && c.rui.getId() == 2 && eng.getId() == 3);
        verificar("habitante registado na colónia", c.marte.getHabitantes().size() == 3);

        verificarErro("email duplicado entre habitantes", DuplicadoException.class,
                () -> c.s.criarHabitante(TipoHabitante.EXPLORADOR, "Outro", "ANA@colonias.pt",
                        "segredo1", "X", c.marte, null));
        verificarErro("email duplicado com gestor", DuplicadoException.class,
                () -> c.s.criarHabitante(TipoHabitante.EXPLORADOR, "Outro", "gil@colonias.pt",
                        "segredo1", "X", c.marte, null));
        verificarErro("email inválido", DadosInvalidosException.class,
                () -> c.s.criarHabitante(TipoHabitante.EXPLORADOR, "Outro", "sem-arroba",
                        "segredo1", "X", c.marte, null));
        verificarErro("cientista sem área", DadosInvalidosException.class,
                () -> c.s.criarHabitante(TipoHabitante.CIENTISTA, "Outro", "o@x.pt",
                        "segredo1", "X", c.marte, " "));
        verificarErro("password curta", DadosInvalidosException.class,
                () -> c.s.criarHabitante(TipoHabitante.EXPLORADOR, "Outro", "o@x.pt",
                        "123", "X", c.marte, null));
        verificar("tentativas falhadas não criaram habitantes", c.s.getHabitantes().size() == 3);

        c.s.alterarDadosHabitante(c.ana, "Ana M. Silva", "ana.silva@colonias.pt", "Astrogeóloga");
        verificar("dados editados", c.ana.getNome().equals("Ana M. Silva")
                && c.ana.getEmail().equals("ana.silva@colonias.pt") && c.ana.getProfissao().equals("Astrogeóloga"));
        verificarErro("editar para email de outro", DuplicadoException.class,
                () -> c.s.alterarDadosHabitante(c.ana, "Ana", "rui@colonias.pt", "X"));
        verificar("edição falhada não altera nada", c.ana.getEmail().equals("ana.silva@colonias.pt"));
        c.s.alterarDadosHabitante(c.ana, "Ana M. Silva", "ana.silva@colonias.pt", "Astrogeóloga");
        verificar("manter o próprio email é permitido", true);
    }

    private static void testarGestoresEMissoes() throws Exception {
        Cenario c = new Cenario();
        verificar("missão começa planeada", c.missao.getEstado() == EstadoMissao.PLANEADA);
        verificar("gestor supervisiona 1 missão", c.gestor.getNumeroMissoesSupervisionadas() == 1);
        verificarErro("designação duplicada na colónia", DuplicadoException.class,
                () -> c.s.criarMissao(c.gestor, "cratera norte", "Outro"));
        verificarErro("objetivo vazio", DadosInvalidosException.class,
                () -> c.s.criarMissao(c.gestor, "Nova", " "));

        verificarErro("iniciar sem equipa", OperacaoInvalidaException.class,
                () -> c.s.avancarEstado(c.gestor, c.missao));
        c.s.adicionarParticipante(c.gestor, c.missao, c.ana);
        verificarErro("participante repetido", DuplicadoException.class,
                () -> c.s.adicionarParticipante(c.gestor, c.missao, c.ana));

        Colonia outra = c.s.criarColonia("Outra", "Lua");
        Habitante forasteiro = c.s.criarHabitante(TipoHabitante.EXPLORADOR, "Fora Dali", "fora@x.pt",
                "segredo1", "Piloto", outra, null);
        verificarErro("habitante de outra colónia", OperacaoInvalidaException.class,
                () -> c.s.adicionarParticipante(c.gestor, c.missao, forasteiro));
        GestorColonia intruso = c.s.criarGestor("Intruso", "intruso@x.pt", "segredo1", outra);
        verificarErro("gestor alheio não pode alterar", OperacaoInvalidaException.class,
                () -> c.s.adicionarParticipante(intruso, c.missao, c.rui));

        c.s.adicionarParticipante(c.gestor, c.missao, c.rui);
        c.s.removerParticipante(c.gestor, c.missao, c.rui);
        verificar("participante removido", !c.missao.temParticipante(c.rui)
                && c.rui.getNumeroMissoesParticipadas() == 0);

        c.s.avancarEstado(c.gestor, c.missao);
        verificar("missão em curso", c.missao.getEstado() == EstadoMissao.EM_CURSO);
        verificarErro("não remover o único participante de missão em curso", OperacaoInvalidaException.class,
                () -> c.s.removerParticipante(c.gestor, c.missao, c.ana));
        verificarErro("só missões planeadas são removidas", OperacaoInvalidaException.class,
                () -> c.s.removerMissao(c.gestor, c.missao));
        c.s.avancarEstado(c.gestor, c.missao);
        verificar("missão concluída", c.missao.getEstado() == EstadoMissao.CONCLUIDA);
        verificarErro("avançar missão concluída", OperacaoInvalidaException.class,
                () -> c.s.avancarEstado(c.gestor, c.missao));
        verificarErro("alterar equipa de missão concluída", OperacaoInvalidaException.class,
                () -> c.s.adicionarParticipante(c.gestor, c.missao, c.rui));

        Missao extra = c.s.criarMissao(c.gestor, "Extra", "Teste");
        c.s.adicionarParticipante(c.gestor, extra, c.rui);
        c.s.removerMissao(c.gestor, extra);
        verificar("remover missão planeada limpa ligações", c.s.getMissoes().size() == 1
                && c.rui.getNumeroMissoesParticipadas() == 0 && c.gestor.getNumeroMissoesSupervisionadas() == 1);
    }

    private static void testarDescobertas() throws Exception {
        Cenario c = new Cenario();
        c.s.adicionarParticipante(c.gestor, c.missao, c.ana);
        LocalDate hoje = LocalDate.now();
        verificarErro("descoberta com missão planeada", OperacaoInvalidaException.class,
                () -> c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.RECURSO, hoje, "Gelo"));
        c.s.avancarEstado(c.gestor, c.missao);

        Descoberta d = c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.RECURSO, hoje, "Gelo subterrâneo");
        verificar("descoberta registada com id 1", d.getId() == 1 && c.missao.getNumeroDescobertas() == 1);
        verificarErro("descoberta duplicada", DuplicadoException.class,
                () -> c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.RECURSO, hoje, "GELO subterrâneo"));
        verificarErro("autor fora da equipa", OperacaoInvalidaException.class,
                () -> c.s.registarDescoberta(c.gestor, c.missao, c.rui, TipoDescoberta.RECURSO, hoje, "X"));
        verificarErro("data futura", DadosInvalidosException.class,
                () -> c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.RECURSO, hoje.plusDays(1), "X"));
        verificarErro("descrição vazia", DadosInvalidosException.class,
                () -> c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.RECURSO, hoje, ""));
        verificarErro("tipo em falta", DadosInvalidosException.class,
                () -> c.s.registarDescoberta(c.gestor, c.missao, c.ana, null, hoje, "X"));
        Descoberta d2 = c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.CONDICOES_PLANETA, hoje, "Tempestade");
        verificar("falhas não gastam ids de descobertas", d2.getId() == 2);
        verificarErro("remover participante com descobertas", OperacaoInvalidaException.class,
                () -> c.s.removerParticipante(c.gestor, c.missao, c.ana));
    }

    private static void testarEstatisticas() throws Exception {
        Cenario c = new Cenario();
        c.s.adicionarParticipante(c.gestor, c.missao, c.ana);
        c.s.avancarEstado(c.gestor, c.missao);
        c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.INFORMACAO_CIENTIFICA,
                LocalDate.now(), "Camadas de basalto");
        verificar("participadas=1, realizadas=0 enquanto em curso",
                c.ana.getNumeroMissoesParticipadas() == 1 && c.ana.getNumeroMissoesRealizadas() == 0);
        verificar("descobertas da Ana = 1", c.ana.getNumeroDescobertas() == 1);
        verificar("Rui sem descobertas", c.rui.getNumeroDescobertas() == 0);
        c.s.avancarEstado(c.gestor, c.missao);
        verificar("realizadas=1 após concluir", c.ana.getNumeroMissoesRealizadas() == 1);
        verificar("colónia tem 1 missão concluída", c.marte.getNumeroMissoesConcluidas() == 1);
        verificar("gestor sem missões ativas", c.gestor.getNumeroMissoesAtivas() == 0);
        verificar("contagem global por estado", c.s.contarMissoes(EstadoMissao.CONCLUIDA) == 1
                && c.s.contarMissoes(EstadoMissao.EM_CURSO) == 0);
        verificar("descobertas globais", c.s.getDescobertas().size() == 1);
    }

    private static void testarRemocoes() throws Exception {
        Cenario c = new Cenario();
        c.s.adicionarParticipante(c.gestor, c.missao, c.ana);
        verificarErro("remover habitante em missão ativa", OperacaoInvalidaException.class,
                () -> c.s.removerHabitante(c.ana));
        verificarErro("remover gestor com missões ativas", OperacaoInvalidaException.class,
                () -> c.s.removerGestor(c.gestor));
        verificarErro("remover colónia não vazia", OperacaoInvalidaException.class,
                () -> c.s.removerColonia(c.marte));
        c.s.avancarEstado(c.gestor, c.missao);
        c.s.avancarEstado(c.gestor, c.missao);
        c.s.removerHabitante(c.ana);
        verificar("habitante removido", !c.s.getHabitantes().contains(c.ana)
                && !c.marte.getHabitantes().contains(c.ana));
        verificarErro("habitante removido já não autentica", AutenticacaoException.class,
                () -> c.s.autenticar("ana@colonias.pt", "segredo1"));
        c.s.criarHabitante(TipoHabitante.EXPLORADOR, "Nova Ana", "ana@colonias.pt", "segredo1", "X", c.marte, null);
        verificar("email libertado após remoção", true);
        c.s.removerGestor(c.gestor);
        verificar("gestor removido", c.s.getGestores().isEmpty());
    }

    private static void testarPersistencia() throws Exception {
        Path pasta = Files.createTempDirectory("colonias-teste");
        Path ficheiro = pasta.resolve("sistema.dat");
        Persistencia p = new Persistencia(ficheiro);

        verificar("sem ficheiro começa sistema novo", p.carregar().getColonias().isEmpty());

        Cenario c = new Cenario();
        c.s.adicionarParticipante(c.gestor, c.missao, c.ana);
        c.s.avancarEstado(c.gestor, c.missao);
        c.s.registarDescoberta(c.gestor, c.missao, c.ana, TipoDescoberta.RECURSO, LocalDate.now(), "Gelo");
        p.guardar(c.s);

        SistemaColonias lido = p.carregar();
        verificar("colónias recuperadas", lido.getColonias().size() == 1);
        verificar("habitantes recuperados", lido.getHabitantes().size() == 2);
        Habitante ana = lido.getHabitantes().get(0);
        verificar("estatísticas recuperadas", ana.getNumeroMissoesParticipadas() == 1 && ana.getNumeroDescobertas() == 1);
        verificar("ligações preservadas", ana.getMissoes().get(0).getEquipa().contains(ana)
                && ana.getMissoes().get(0).getGestor() == lido.getGestores().get(0));
        verificar("login após recarregar", lido.autenticar("ana@colonias.pt", "segredo1") == ana);
        Colonia nova = lido.criarColonia("Depois", "Io");
        verificar("contadores de ids continuam", nova.getId() == 2);
        verificarErro("unicidade mantém-se após recarregar", DuplicadoException.class,
                () -> lido.criarHabitante(TipoHabitante.EXPLORADOR, "X", "ana@colonias.pt", "segredo1", "Y",
                        lido.getColonias().get(0), null));

        Files.write(ficheiro, "isto não é um objeto serializado".getBytes());
        verificarErro("ficheiro corrompido", PersistenciaException.class, p::carregar);
        Path arquivo = p.arquivarFicheiroDanificado();
        verificar("ficheiro danificado arquivado", Files.exists(arquivo) && !p.existe());

        try {
            Files.walk(pasta).sorted(java.util.Comparator.reverseOrder()).forEach(f -> f.toFile().delete());
        } catch (IOException e) {
            // limpeza best-effort
        }
    }
}
