package frontend;

import java.util.Scanner;

import backend.Habitante;
import backend.Missao;

public class MenuHabitante{

    private Scanner teclado;

    // Construtor
    public MenuHabitante( Scanner teclado){
        
        this.teclado = teclado;
    }

    // Menu principal do habitante

    public void mostrarMenu(Habitante habitante){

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
            switch (opcao){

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

    private void consultarDados(Habitante habitante){

        System.out.println("\n===== DADOS PESSOAIS =====");

        System.out.println("ID: " + habitante.getIdHabitante());
        System.out.println("Nome: " + habitante.getNome());
        System.out.println("Email: " + habitante.getEmail());
        System.out.println("Profissão: " + habitante.getProfissao());

        if (habitante.getColonia() != null){//se tiver colonia associada
            System.out.println("Colónia: "+ habitante.getColonia().getNome());
        } else{
            System.out.println("Colónia: Sem colónia associada");
        }
    }

    // Consultar missões

    private void consultarMissoes(Habitante habitante){

        System.out.println("\n===== AS MINHAS MISSÕES ATUAIS =====");

        if (habitante.getMissoes().isEmpty()){//verifica se o habitante esta associado a missoes
            System.out.println("Não estás associado a nenhuma missão atualmente.");
        } else {
            for (Missao missao : habitante.getMissoes()){//percorre todas as missoes em que o habitante participa e mostra-as
                mostrarMissao(missao);
            }
        }

        System.out.println("\n===== HISTÓRICO DE PARTICIPAÇÕES =====");

        if (habitante.getHistoricoParticipacoes().isEmpty()){//verifica se o historico ta vazio
            System.out.println("Ainda não tens participações no histórico.");
        } else {
            for (Missao missao : habitante.getHistoricoParticipacoes()){//percorre todas as missoes guardaadas no histórico e mostra-as
                mostrarMissao(missao);
            }
        }

        System.out.println("------------------------------");
    }

    private void mostrarMissao(Missao missao){//mostra dados importantes sobre as missoes

        System.out.println("------------------------------");
        System.out.println("ID: " + missao.getIdMissao());
        System.out.println("Designação: " + missao.getDesignacao());
        System.out.println("Objetivo: " + missao.getObjetivo());
        System.out.println("Estado: " + missao.getEstado());
        System.out.println("Gestor responsável: " + missao.getGestorResponsavel().getNome() );
        System.out.println("Número de participantes atuais: " +  missao.getEquipaParticipante().size());
        System.out.println("Número de descobertas: " + missao.getDescobertas().size());
    }

    // Consultar estatísticas

    private void consultarEstatisticas(Habitante habitante) {//apresenta as estatisticas de um habitante

        System.out.println("\n===== AS MINHAS ESTATÍSTICAS =====");

        System.out.println("Missões concluídas: " + habitante.calcularNumeroMissoes());

        System.out.println("Descobertas registadas: " + habitante.calcularNumeroDescobertas());

        System.out.println("Missões atuais: " + habitante.getMissoes().size());

        System.out.println("Participações no histórico: " + habitante.getHistoricoParticipacoes().size());
    }
}
