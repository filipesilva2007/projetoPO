
package frontend;

import java.util.Scanner;

import backend.Habitante;
import backend.Missao;

public class MenuHabitante {

    
    private Scanner teclado;

    // Construtor

    public MenuHabitante( Scanner teclado) {
        
        this.teclado = teclado;
    }

    // Menu principal do habitante

    public void mostrarMenu(Habitante habitante) {

        int opcao;

        do {
            System.out.println("\n==================================");
            System.out.println("          MENU HABITANTE");
            System.out.println("==================================");
            System.out.println("1 - Consultar dados pessoais");
            System.out.println("2 - Consultar missões");
            System.out.println("3 - Consultar estatísticas");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            opcao = Leitura.lerInteiro(teclado);

            switch (opcao) {

                case 1:
                    consultarDados(habitante);
                    break;

                case 2:
                    consultarMissoes(habitante);
                    break;

                case 3:
                    consultarEstatisticas(habitante);
                    break;

                case 0:
                    System.out.println("A voltar ao menu anterior...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // Consultar dados pessoais

    private void consultarDados(Habitante habitante) {

        System.out.println("\n===== DADOS PESSOAIS =====");

        System.out.println("ID: " + habitante.getIdHabitante());
        System.out.println("Nome: " + habitante.getNome());
        System.out.println("Email: " + habitante.getEmail());
        System.out.println("Profissão: " + habitante.getProfissao());

        if (habitante.getColonia() != null) {
            System.out.println("Colónia: "
                    + habitante.getColonia().getNome());
        } else {
            System.out.println("Colónia: Sem colónia associada");
        }
    }

    // Consultar missões

    private void consultarMissoes(Habitante habitante) {

        System.out.println("\n===== AS MINHAS MISSÕES =====");

        if (habitante.getMissoes().isEmpty()) {
            System.out.println("Não estás associado a nenhuma missão.");
            return;
        }

        for (Missao missao : habitante.getMissoes()) {

            System.out.println("------------------------------");
            System.out.println("ID: " + missao.getIdMissao());
            System.out.println("Designação: " + missao.getDesignacao());
            System.out.println("Objetivo: " + missao.getObjetivo());
            System.out.println("Estado: " + missao.getEstado());
            System.out.println("Gestor responsável: "
                    + missao.getGestorResponsavel().getNome());
            System.out.println("Número de participantes: "
                    + missao.getEquipaParticipante().size());
            System.out.println("Número de descobertas: "
                    + missao.getDescobertas().size());
        }

        System.out.println("------------------------------");
    }

    // Consultar estatísticas

    private void consultarEstatisticas(Habitante habitante) {

        System.out.println("\n===== AS MINHAS ESTATÍSTICAS =====");

        System.out.println("Missões concluídas: "
                + habitante.calcularNumeroMissoes());

        System.out.println("Descobertas registadas: "
                + habitante.calcularNumeroDescobertas());

        System.out.println("Total de missões associadas: "
                + habitante.getMissoes().size());
    }
}
