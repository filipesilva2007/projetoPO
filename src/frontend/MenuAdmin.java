
package frontend;

import java.util.Scanner;

import backend.Sistema;
import backend.AdminColonia;
import backend.Colonia;
import backend.Utilizador;
import backend.Habitante;
import backend.GestorColonia;

public class MenuAdmin {

    private Sistema sistema;
    private Scanner teclado;

    public MenuAdmin(Sistema sistema, Scanner teclado) {
        this.sistema = sistema;
        this.teclado = teclado;
    }

    public void mostrarMenu(AdminColonia admin) {

        int opcao;

        do {
            System.out.println("\n===== MENU ADMINISTRADOR =====");
            System.out.println("1 - Criar colonia");
            System.out.println("2 - Listar colonias");
            System.out.println("3 - Remover colonia");
            System.out.println("4 - Associar habitante a colonia");
            System.out.println("5 - Associar gestor a colonia");
            System.out.println("6 - Remover habitante de colonia");
            System.out.println("7 - Remover gestor de colonia");
            System.out.println("8 - Consultar estatisticas");
            System.out.println("9 - Consultar utilizadores por colonia");
            System.out.println("10 - Consultar utilizadores sem colonia");
            System.out.println("11 - Remover utilizador do sistema");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");

            opcao = Leitura.lerInteiro(teclado);

            switch (opcao) {

                case 1:
                    criarColonia();
                    break;

                case 2:
                    listarColonias();
                    break;

                case 3:
                    removerColonia();
                    break;

                case 4:
                    associarHabitante();
                    break;

                case 5:
                    associarGestor();
                    break;

                case 6:
                    removerHabitante();
                    break;

                case 7:
                    removerGestor();
                    break;

                case 8:
                    consultarEstatisticas();
                    break;

                case 9:
                    consultarUtilizadoresPorColonia();
                    break;

                case 10:
                    consultarUtilizadoresSemColonia();
                    break;

                case 11:
                    removerUtilizadorSistema();
                    break;

                case 0:
                    System.out.println("A voltar ao menu anterior...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    // 1 - Criar colonia
    private void criarColonia() {

        System.out.println("\n===== CRIAR COLONIA =====");

        System.out.print("Nome da colonia: ");
        String nome = teclado.nextLine();

        System.out.print("Planeta: ");
        String planeta = teclado.nextLine();

        Colonia colonia = new Colonia(nome, planeta);

        if (sistema.adicionarColonia(colonia)) {
            System.out.println("Colonia criada com sucesso!");
        } else {
            System.out.println("Nao foi possivel criar a colonia.");
        }
    }

    // 2 - Listar colonias
    private void listarColonias() {

        System.out.println("\n===== LISTA DE COLONIAS =====");

        if (sistema.getColonias().isEmpty()) {
            System.out.println("Nao existem colonias registadas.");
            return;
        }

        for (Colonia colonia : sistema.getColonias()) {
            System.out.println(colonia);
        }
    }

    // 3 - Remover colonia
    private void removerColonia() {

        listarColonias();

        if (sistema.getColonias().isEmpty()) {
            return;
        }

        System.out.print("\nID da colonia a remover: ");
        int id = Integer.parseInt(teclado.nextLine());

        if (sistema.removerColonia(id)) {
            System.out.println("Colonia removida com sucesso!");
        } else {
            System.out.println("Nao foi possivel remover a colonia.");
            System.out.println("Verifique se existe e se nao tem elementos associados.");
        }
    }

    // 4 - Associar habitante a colonia
    private void associarHabitante() {

        System.out.println("\n===== ASSOCIAR HABITANTE =====");

        listarColonias();

        if (sistema.getColonias().isEmpty()) {
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Integer.parseInt(teclado.nextLine());

        System.out.print("Email do habitante: ");
        String email = teclado.nextLine();

        Utilizador utilizador =
                sistema.procurarUtilizadorPorEmail(email);

        if (!(utilizador instanceof Habitante)) {
            System.out.println("Habitante nao encontrado.");
            return;
        }

        if (sistema.adicionarHabitanteAColonia(idColonia, email)) {
            System.out.println("Habitante associado com sucesso!");
        } else {
            System.out.println("Nao foi possivel associar o habitante.");
            System.out.println("Verifique se ja pertence a outra colonia.");
        }
    }

    // 5 - Associar gestor a colonia
    private void associarGestor() {

        System.out.println("\n===== ASSOCIAR GESTOR =====");

        listarColonias();

        if (sistema.getColonias().isEmpty()) {
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Integer.parseInt(teclado.nextLine());

        System.out.print("Email do gestor: ");
        String email = teclado.nextLine();

        Utilizador utilizador =
                sistema.procurarUtilizadorPorEmail(email);

        if (!(utilizador instanceof GestorColonia)) {
            System.out.println("Gestor nao encontrado.");
            return;
        }

        if (sistema.adicionarGestorAColonia(idColonia, email)) {
            System.out.println("Gestor associado com sucesso!");
        } else {
            System.out.println("Nao foi possivel associar o gestor.");
            System.out.println("Verifique se ja pertence a outra colonia.");
        }
    }

    // 6 - Remover habitante de colonia
    private void removerHabitante() {

        System.out.println("\n===== REMOVER HABITANTE DA COLONIA =====");

        listarColonias();

        if (sistema.getColonias().isEmpty()) {
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Integer.parseInt(teclado.nextLine());

        System.out.print("Email do habitante: ");
        String email = teclado.nextLine();

        if (sistema.removerHabitanteDaColonia(idColonia, email)) {
            System.out.println("Habitante removido da colonia!");
        } else {
            System.out.println("Nao foi possivel remover o habitante.");
        }
    }

    // 7 - Remover gestor de colonia
    private void removerGestor() {

        System.out.println("\n===== REMOVER GESTOR DA COLONIA =====");

        listarColonias();

        if (sistema.getColonias().isEmpty()) {
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Integer.parseInt(teclado.nextLine());

        System.out.print("Email do gestor: ");
        String email = teclado.nextLine();

        if (sistema.removerGestorDaColonia(idColonia, email)) {
            System.out.println("Gestor removido da colonia!");
        } else {
            System.out.println("Nao foi possivel remover o gestor.");
        }
    }

    // 8 - Consultar estatisticas
    private void consultarEstatisticas() {

        System.out.println("\n===== ESTATISTICAS DO SISTEMA =====");

        int totalHabitantes = 0;
        int totalGestores = 0;
        int totalMissoes = 0;
        int missoesConcluidas = 0;

        for (Colonia colonia : sistema.getColonias()) {

            totalHabitantes += colonia.getHabitantes().size();
            totalGestores += colonia.getGestores().size();
            totalMissoes += colonia.getMissoes().size();
            missoesConcluidas += colonia.calcularMissoesConcluidas();
        }

        System.out.println("Total de colonias: "
                + sistema.getColonias().size());

        System.out.println("Total de habitantes associados: "
                + totalHabitantes);

        System.out.println("Total de gestores associados: "
                + totalGestores);

        System.out.println("Total de missoes: "
                + totalMissoes);

        System.out.println("Missoes concluidas: "
                + missoesConcluidas);
    }

    // 9 - Consultar utilizadores por colonia
    private void consultarUtilizadoresPorColonia() {

        System.out.println("\n===== UTILIZADORES POR COLONIA =====");

        if (sistema.getColonias().isEmpty()) {
            System.out.println("Nao existem colonias registadas.");
            return;
        }

        for (Colonia colonia : sistema.getColonias()) {

            System.out.println("\n==================================");
            System.out.println("COLONIA: " + colonia.getNome());
            System.out.println("ID: " + colonia.getId());
            System.out.println("PLANETA: " + colonia.getPlaneta());

            // Habitantes
            System.out.println("\n--- HABITANTES ---");

            if (colonia.getHabitantes().isEmpty()) {
                System.out.println("Nao existem habitantes associados.");
            } else {

                for (Habitante habitante : colonia.getHabitantes()) {

                    System.out.println("ID: " + habitante.getIdHabitante());
                    System.out.println("Nome: " + habitante.getNome());
                    System.out.println("Email: " + habitante.getEmail());
                    System.out.println("Profissao: " + habitante.getProfissao());
                    System.out.println("------------------------");
                }
            }

            // Gestores
            System.out.println("\n--- GESTORES ---");

            if (colonia.getGestores().isEmpty()) {
                System.out.println("Nao existem gestores associados.");
            } else {

                for (GestorColonia gestor : colonia.getGestores()) {

                    System.out.println("ID: " + gestor.getIdGestor());
                    System.out.println("Nome: " + gestor.getNome());
                    System.out.println("Email: " + gestor.getEmail());
                    System.out.println("------------------------");
                }
            }
        }
    }

    // 10 - Consultar utilizadores sem colonia
    private void consultarUtilizadoresSemColonia() {

        System.out.println("\n===== UTILIZADORES SEM COLONIA =====");

        boolean encontrouHabitantes = false;
        boolean encontrouGestores = false;

        // Procurar habitantes sem colonia
        System.out.println("\n--- HABITANTES SEM COLONIA ---");

        for (Utilizador utilizador :
                sistema.getListaUtilizadores().getUtilizadores()) {

            if (utilizador instanceof Habitante) {

                Habitante habitante = (Habitante) utilizador;

                if (habitante.getColonia() == null) {

                    encontrouHabitantes = true;

                    System.out.println("ID: " + habitante.getIdHabitante());
                    System.out.println("Nome: " + habitante.getNome());
                    System.out.println("Email: " + habitante.getEmail());
                    System.out.println("Profissao: " + habitante.getProfissao());
                    System.out.println("------------------------");
                }
            }
        }

        if (!encontrouHabitantes) {
            System.out.println("Nao existem habitantes sem colonia.");
        }

        // Procurar gestores sem colonia
        System.out.println("\n--- GESTORES SEM COLONIA ---");

        for (Utilizador utilizador :
                sistema.getListaUtilizadores().getUtilizadores()) {

            if (utilizador instanceof GestorColonia) {

                GestorColonia gestor = (GestorColonia) utilizador;

                if (gestor.getColonia() == null) {

                    encontrouGestores = true;

                    System.out.println("ID: " + gestor.getIdGestor());
                    System.out.println("Nome: " + gestor.getNome());
                    System.out.println("Email: " + gestor.getEmail());
                    System.out.println("------------------------");
                }
            }
        }

        if (!encontrouGestores) {
            System.out.println("Nao existem gestores sem colonia.");
        }
    }

    // 11 - Remover utilizador do sistema
private void removerUtilizadorSistema() {

    System.out.println("\n===== REMOVER UTILIZADOR DO SISTEMA =====");

    System.out.print("Email do utilizador: ");
    String email = teclado.nextLine();

    Utilizador utilizador = sistema.procurarUtilizadorPorEmail(email);

    if (utilizador == null) {
        System.out.println("Utilizador nao encontrado.");
        return;
    }

    // Apenas permite remover habitantes e gestores
    if (!(utilizador instanceof Habitante) &&
            !(utilizador instanceof GestorColonia)) {

        System.out.println("Nao e possivel remover este tipo de utilizador.");
        return;
    }

    System.out.println("Utilizador encontrado: " + utilizador.getNome());

    System.out.print("Tem a certeza que pretende eliminar esta conta? (S/N): ");
    String confirmacao = teclado.nextLine();

    if (!confirmacao.equalsIgnoreCase("S")) {
        System.out.println("Operacao cancelada.");
        return;
    }

    if (sistema.removerUtilizador(email)) {
        System.out.println("Utilizador removido definitivamente do sistema!");
    } else {
        System.out.println("Nao foi possivel remover o utilizador.");
        System.out.println("Verifique se ainda pertence a uma colonia ou tem missoes associadas.");
    }
}
}
