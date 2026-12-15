package frontend;

import java.util.Scanner;
import java.time.LocalDate;

import backend.GestorColonia;
import backend.Colonia;
import backend.Habitante;
import backend.Missao;
import backend.Descoberta;
import backend.EstadoMissao;

public class MenuGestor {

    private Scanner teclado;

    // Construtor

    public MenuGestor( Scanner teclado) {
        
        this.teclado = teclado;
    }

    // Menu principal

    public void mostrarMenu(GestorColonia gestor) {

        int opcao;

        do {
            System.out.println("\n==================================");
            System.out.println("           MENU GESTOR");
            System.out.println("==================================");
            System.out.println("1 - Criar missão");
            System.out.println("2 - Listar missões");
            System.out.println("3 - Adicionar participante");
            System.out.println("4 - Remover participante");
            System.out.println("5 - Registar descoberta");
            System.out.println("6 - Alterar estado de missão");
            System.out.println("7 - Consultar estatísticas");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");

            opcao = Leitura.lerInteiro(teclado);

            switch (opcao) {

                case 1:
                    criarMissao(gestor);
                    break;

                case 2:
                    listarMissoes(gestor);
                    break;

                case 3:
                    adicionarParticipante(gestor);
                    break;

                case 4:
                    removerParticipante(gestor);
                    break;

                case 5:
                    registarDescoberta(gestor);
                    break;

                case 6:
                    alterarEstadoMissao(gestor);
                    break;

                case 7:
                    consultarEstatisticas(gestor);
                    break;

                case 0:
                    System.out.println("A voltar ao menu anterior...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // Criar missão

    private void criarMissao(GestorColonia gestor) {

        Colonia colonia = gestor.getColonia();

        if (colonia == null) {
            System.out.println("O gestor não está associado a nenhuma colónia!");
            return;
        }

        System.out.println("\n===== CRIAR MISSÃO =====");

        System.out.print("Designação: ");
        String designacao = teclado.nextLine();

        System.out.print("Objetivo: ");
        String objetivo = teclado.nextLine();

        if (designacao.isBlank() || objetivo.isBlank()) {
            System.out.println("Preencha todos os campos!");
            return;
        }

        Missao missao = new Missao(designacao, objetivo, gestor);

        if (colonia.adicionarMissao(missao)) {
            System.out.println("Missão criada com sucesso!");
        } else {
            System.out.println("Não foi possível criar a missão!");
        }
    }

    // Listar missões

    private void listarMissoes(GestorColonia gestor) {

        Colonia colonia = gestor.getColonia();

        if (colonia == null || colonia.getMissoes().isEmpty()) {
            System.out.println("Não existem missões registadas.");
            return;
        }

        System.out.println("\n===== MISSÕES DA COLÓNIA =====");

        for (Missao missao : colonia.getMissoes()) {

            if (missao.getGestorResponsavel() == gestor) {
                System.out.println("------------------------------");
                System.out.println(missao);
            }
        }
    }

    // Procurar missão pelo ID

    private Missao procurarMissao(GestorColonia gestor) {

        System.out.print("ID da missão: ");
        int id = Integer.parseInt(teclado.nextLine());

        Colonia colonia = gestor.getColonia();

        if (colonia == null) {
            return null;
        }

        for (Missao missao : colonia.getMissoes()) {

            if (missao.getIdMissao() == id &&
                    missao.getGestorResponsavel() == gestor) {
                return missao;
            }
        }

        return null;
    }

    // Adicionar participante

    private void adicionarParticipante(GestorColonia gestor) {

        System.out.println("\n===== ADICIONAR PARTICIPANTE =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null) {
            System.out.println("Missão não encontrada!");
            return;
        }

        Colonia colonia = gestor.getColonia();

        if (colonia.getHabitantes().isEmpty()) {
            System.out.println("A colónia não tem habitantes!");
            return;
        }

        System.out.println("\nHabitantes da colónia:");

        for (Habitante habitante : colonia.getHabitantes()) {
            System.out.println(habitante.getIdHabitante()
                    + " - " + habitante.getNome());
        }

        System.out.print("ID do habitante: ");
        int idHabitante = Integer.parseInt(teclado.nextLine());

        Habitante habitanteEscolhido = null;

        for (Habitante habitante : colonia.getHabitantes()) {

            if (habitante.getIdHabitante() == idHabitante) {
                habitanteEscolhido = habitante;
                break;
            }
        }

        if (habitanteEscolhido == null) {
            System.out.println("Habitante não encontrado!");
            return;
        }

        if (missao.adicionarParticipante(habitanteEscolhido)) {
            System.out.println("Participante adicionado com sucesso!");
        } else {
            System.out.println("Não foi possível adicionar o participante!");
        }
    }

    // Remover participante

    private void removerParticipante(GestorColonia gestor) {

        System.out.println("\n===== REMOVER PARTICIPANTE =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null) {
            System.out.println("Missão não encontrada!");
            return;
        }

        if (missao.getEquipaParticipante().isEmpty()) {
            System.out.println("A missão não tem participantes!");
            return;
        }

        System.out.println("\nParticipantes:");

        for (Habitante habitante : missao.getEquipaParticipante()) {
            System.out.println(habitante.getIdHabitante()
                    + " - " + habitante.getNome());
        }

        System.out.print("ID do habitante: ");
        int idHabitante = Integer.parseInt(teclado.nextLine());

        Habitante habitanteEscolhido = null;

        for (Habitante habitante : missao.getEquipaParticipante()) {

            if (habitante.getIdHabitante() == idHabitante) {
                habitanteEscolhido = habitante;
                break;
            }
        }

        if (habitanteEscolhido == null) {
            System.out.println("Participante não encontrado!");
            return;
        }

        if (missao.removerParticipante(habitanteEscolhido)) {
            System.out.println("Participante removido com sucesso!");
        } else {
            System.out.println("Não foi possível remover o participante!");
        }
    }

    // Registar descoberta

    private void registarDescoberta(GestorColonia gestor) {

        System.out.println("\n===== REGISTAR DESCOBERTA =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null) {
            System.out.println("Missão não encontrada!");
            return;
        }

        if (missao.getEquipaParticipante().isEmpty()) {
            System.out.println("A missão não tem participantes!");
            return;
        }

        System.out.println("\nParticipantes:");

        for (Habitante habitante : missao.getEquipaParticipante()) {
            System.out.println(habitante.getIdHabitante()
                    + " - " + habitante.getNome());
        }

        System.out.print("ID do responsável: ");
        int idHabitante = Integer.parseInt(teclado.nextLine());

        Habitante responsavel = null;

        for (Habitante habitante : missao.getEquipaParticipante()) {

            if (habitante.getIdHabitante() == idHabitante) {
                responsavel = habitante;
                break;
            }
        }

        if (responsavel == null) {
            System.out.println("Responsável não encontrado na equipa!");
            return;
        }

        System.out.print("Tipo de descoberta: ");
        String tipo = teclado.nextLine();

        System.out.print("Descrição: ");
        String descricao = teclado.nextLine();

        if (tipo.isBlank() || descricao.isBlank()) {
            System.out.println("Preencha todos os campos!");
            return;
        }

        Descoberta descoberta = new Descoberta(
                missao,
                responsavel,
                tipo,
                LocalDate.now(),
                descricao
        );

        if (missao.adicionarDescoberta(descoberta)) {
            System.out.println("Descoberta registada com sucesso!");
        } else {
            System.out.println("Não foi possível registar a descoberta!");
        }
    }

    // Alterar estado da missão

    private void alterarEstadoMissao(GestorColonia gestor) {

        System.out.println("\n===== ALTERAR ESTADO =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null) {
            System.out.println("Missão não encontrada!");
            return;
        }

        System.out.println("Estado atual: " + missao.getEstado());

        System.out.println("\n1 - PLANEADA");
        System.out.println("2 - EM_CURSO");
        System.out.println("3 - CONCLUIDA");
        System.out.print("Novo estado: ");

        int opcao = Integer.parseInt(teclado.nextLine());

        switch (opcao) {

            case 1:
                missao.alterarEstado(EstadoMissao.PLANEADA);
                break;

            case 2:
                missao.alterarEstado(EstadoMissao.EM_CURSO);
                break;

            case 3:
                missao.alterarEstado(EstadoMissao.CONCLUIDA);
                break;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        System.out.println("Estado atualizado com sucesso!");
    }

    // Consultar estatísticas

    private void consultarEstatisticas(GestorColonia gestor) {

        System.out.println("\n===== ESTATÍSTICAS =====");

        System.out.println("Gestor: " + gestor.getNome());

        System.out.println("Missões supervisionadas: "
                + gestor.calcularMissoesSupervisionadas());

        Colonia colonia = gestor.getColonia();

        if (colonia != null) {
            System.out.println("Missões concluídas na colónia: "
                    + colonia.calcularMissoesConcluidas());
        }
    }
}
