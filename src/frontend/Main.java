
package frontend;

import java.time.LocalDate;

import backend.AdminColonia;
import backend.Cientista;
import backend.Colonia;
import backend.Descoberta;
import backend.Engenheiro;
import backend.EstadoMissao;
import backend.Explorador;
import backend.GestorColonia;
import backend.Habitante;
import backend.Missao;
import backend.Persistencia;
import backend.Sistema;
import backend.Utilizador;

public class Main {

    public static void main(String[] args) {

        // =================================
        // 1. CRIAR O SISTEMA
        // =================================

        Sistema sistema = new Sistema();

        System.out.println("===== SISTEMA =====");


        // =================================
        // 2. CRIAR COLÓNIA
        // =================================

        Colonia colonia = new Colonia(
            "Nova Esperança", "Marte"
        );

        sistema.adicionarColonia(colonia);

        System.out.println("\n===== COLÓNIA =====");
        System.out.println(colonia);


        // =================================
        // 3. CRIAR UTILIZADORES
        // =================================

        Cientista ana = new Cientista(
            "Ana Silva", "ana@email.com",
            "Cientista", "Biologia"
        );

        Engenheiro rui = new Engenheiro(
            "Rui Costa", "rui@email.com",
            "Engenheiro", "Robótica"
        );

        Explorador eva = new Explorador(
            "Eva Lopes", "eva@email.com",
            "Exploradora", "Cratera Norte"
        );

        GestorColonia gestor = new GestorColonia(
            "Carlos Santos", "carlos@email.com"
        );

        AdminColonia admin = new AdminColonia(
            "Maria Lopes", "maria@email.com"
        );


        // =================================
        // 4. REGISTAR UTILIZADORES
        // =================================

        System.out.println("\n===== REGISTAR UTILIZADORES =====");

        System.out.println(sistema.registarUtilizador(ana));
        System.out.println(sistema.registarUtilizador(rui));
        System.out.println(sistema.registarUtilizador(eva));
        System.out.println(sistema.registarUtilizador(gestor));
        System.out.println(sistema.registarUtilizador(admin));

        // Testar email repetido

        AdminColonia adminRepetido = new AdminColonia(
            "Outro Admin", "ana@email.com"
        );

        System.out.println("Email repetido: "
            + sistema.registarUtilizador(adminRepetido));


        // =================================
        // 5. ADICIONAR HABITANTES À COLÓNIA
        // =================================

        System.out.println("\n===== HABITANTES =====");

        colonia.adicionarHabitante(ana);
        colonia.adicionarHabitante(rui);
        colonia.adicionarHabitante(eva);

        System.out.println(colonia);


        // =================================
        // 6. ASSOCIAR GESTOR À COLÓNIA
        // =================================

        System.out.println("\n===== GESTOR =====");

        colonia.adicionarGestor(gestor);

        System.out.println("Gestor: " + gestor.getNome());

        System.out.println("Missões supervisionadas: "
            + gestor.calcularMissoesSupervisionadas());


        // =================================
        // 7. CRIAR MISSÃO
        // =================================

        System.out.println("\n===== MISSÃO =====");

        Missao missao = new Missao(
            "Exploração da Cratera",
            "Recolher amostras de solo",
            gestor
        );

        colonia.adicionarMissao(missao);

        missao.adicionarParticipante(ana);
        missao.adicionarParticipante(rui);
        missao.adicionarParticipante(eva);

        System.out.println(missao);


        // =================================
        // 8. ALTERAR ESTADO DA MISSÃO
        // =================================

        missao.alterarEstado(EstadoMissao.EM_CURSO);

        System.out.println("\nEstado da missão: "
            + missao.getEstado());


        // =================================
        // 9. REGISTAR DESCOBERTA
        // =================================

        System.out.println("\n===== DESCOBERTA =====");

        Descoberta descoberta = new Descoberta(
            missao,
            ana,
            "Biológica",
            LocalDate.now(),
            "Possíveis vestígios de vida microbiana"
        );

        missao.adicionarDescoberta(descoberta);

        System.out.println(descoberta);


        // =================================
        // 10. CONCLUIR MISSÃO
        // =================================

        missao.alterarEstado(EstadoMissao.CONCLUIDA);

        System.out.println("\n===== ESTATÍSTICAS =====");

        System.out.println("Missões concluídas na colónia: "
            + colonia.calcularMissoesConcluidas());

        System.out.println("Missões concluídas pela Ana: "
            + ana.calcularNumeroMissoes());

        System.out.println("Descobertas registadas pela Ana: "
            + ana.calcularNumeroDescobertas());

        System.out.println("Missões supervisionadas pelo gestor: "
            + gestor.calcularMissoesSupervisionadas());


        // =================================
        // 11. PROCURAR UTILIZADOR
        // =================================

        System.out.println("\n===== PESQUISA =====");

        Utilizador encontrado =
            sistema.procurarUtilizadorPorEmail("ana@email.com");

        if (encontrado != null) {
            System.out.println("Utilizador encontrado: "
                + encontrado.getNome());
        } else {
            System.out.println("Utilizador não encontrado.");
        }


        // =================================
        // 12. REMOVER UTILIZADOR
        // =================================

        System.out.println("\n===== REMOÇÃO =====");

        System.out.println("Remover administrador: "
            + sistema.removerUtilizador("maria@email.com"));

        System.out.println("Remover novamente: "
            + sistema.removerUtilizador("maria@email.com"));


        // =================================
        // 13. LISTAR COLÓNIAS
        // =================================

        System.out.println("\n===== TODAS AS COLÓNIAS =====");

        for (Colonia c : sistema.getColonias()) {
            System.out.println(c);
        }


        // =================================
        // 14. GUARDAR SISTEMA
        // =================================

        System.out.println("\n===== PERSISTÊNCIA =====");

        try {

            Persistencia.guardarSistema(sistema, "sistema.dat");

            System.out.println("Sistema guardado com sucesso!");


            // =================================
            // 15. CARREGAR SISTEMA
            // =================================

            Sistema sistemaCarregado =
                Persistencia.carregarSistema("sistema.dat");

            System.out.println("Sistema carregado com sucesso!");


            // =================================
            // 16. VERIFICAR DADOS RECUPERADOS
            // =================================

            System.out.println("\n===== DADOS RECUPERADOS =====");

            for (Colonia coloniaCarregada :
                    sistemaCarregado.getColonias()) {

                System.out.println(coloniaCarregada);
            }

            Utilizador utilizadorCarregado =
                sistemaCarregado.procurarUtilizadorPorEmail(
                    "ana@email.com"
                );

            if (utilizadorCarregado != null) {
                System.out.println(
                    "Utilizador recuperado: "
                    + utilizadorCarregado.getNome()
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Erro na persistência: " + e.getMessage()
            );

            e.printStackTrace();
        }

        System.out.println("\n===== FIM DOS TESTES =====");
    }
}
