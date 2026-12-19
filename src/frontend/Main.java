
package frontend;

import java.util.Scanner;

import backend.AdminColonia;
import backend.Cientista;
import backend.Engenheiro;
import backend.Explorador;
import backend.GestorColonia;
import backend.Habitante;
import backend.Persistencia;
import backend.Sistema;
import backend.Utilizador;

public class Main {

    private static Scanner teclado;
    private static Sistema sistema;

    public static void main(String[] args) {

        teclado = new Scanner(System.in);
        carregarSistema();

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE COLONIAS ESPACIAIS =====");

            if (!existeAdministrador()) {

                System.out.println("Ainda nao existe administrador.");
                System.out.println("1 - Criar primeiro administrador");
                System.out.println("0 - Sair");

            } else {

                System.out.println("1 - Iniciar sessao");
                System.out.println("2 - Criar conta de habitante");
                System.out.println("3 - Criar conta de gestor");
                System.out.println("0 - Sair");
            }

            System.out.print("Opcao: ");
            opcao = Leitura.lerInteiro(teclado);

            if (!existeAdministrador()) {

                switch (opcao) {
                    case 1:
                        criarPrimeiroAdministrador();
                        break;

                    case 0:
                        guardarSistema();
                        System.out.println("A sair do sistema...");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }

            } else {

                switch (opcao) {
                    case 1:
                        iniciarSessao();
                        break;

                    case 2:
                        criarContaHabitante();
                        break;

                    case 3:
                        criarContaGestor();
                        break;

                    case 0:
                        guardarSistema();
                        System.out.println("A sair do sistema...");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }
            }

        } while (opcao != 0);

        teclado.close();
    }

    private static void carregarSistema() {

        try {
            sistema = Persistencia.carregarSistema("sistema.dat");
            System.out.println("Sistema carregado com sucesso!");

        } catch (Exception e) {
            sistema = new Sistema();
            System.out.println("Foi criado um novo sistema.");
        }
    }

    private static void guardarSistema() {

        try {
            Persistencia.guardarSistema(sistema, "sistema.dat");
            System.out.println("Dados guardados com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao guardar os dados: " + e.getMessage());
        }
    }

    private static boolean existeAdministrador() {

        for (Utilizador utilizador :
                sistema.getListaUtilizadores().getUtilizadores()) {

            if (utilizador instanceof AdminColonia) {
                return true;
            }
        }

        return false;
    }

    private static void criarPrimeiroAdministrador() {

        System.out.println("\n===== CRIAR PRIMEIRO ADMINISTRADOR =====");

        System.out.print("Nome completo: ");
        String nome = teclado.nextLine();

        System.out.print("Email: ");
        String email = teclado.nextLine();

        System.out.print("Password: ");
        String password = teclado.nextLine();

        AdminColonia admin =
                new AdminColonia(nome, email, password);

        if (sistema.registarUtilizador(admin)) {

            System.out.println("Administrador criado com sucesso!");
            guardarSistema();

        } else {
            System.out.println("Nao foi possivel criar o administrador.");
        }
    }

    private static void criarContaHabitante() {

        System.out.println("\n===== CRIAR CONTA DE HABITANTE =====");

        System.out.print("Nome completo: ");
        String nome = teclado.nextLine();

        System.out.print("Email institucional: ");
        String email = teclado.nextLine();

        System.out.print("Password: ");
        String password = teclado.nextLine();

        System.out.println("\nEscolha a sua profissao:");
        System.out.println("1 - Cientista");
        System.out.println("2 - Engenheiro");
        System.out.println("3 - Explorador");
        System.out.print("Opcao: ");

        int opcao = Integer.parseInt(teclado.nextLine());

        Habitante habitante = null;

        switch (opcao) {

            case 1:
                System.out.print("Area cientifica: ");
                String area = teclado.nextLine();

                habitante = new Cientista(
                    nome, email, password, "Cientista", area
                );
                break;

            case 2:
                System.out.print("Especialidade tecnica: ");
                String especialidade = teclado.nextLine();

                habitante = new Engenheiro(
                    nome, email, password, "Engenheiro", especialidade
                );
                break;

            case 3:
                System.out.print("Local de exploracao: ");
                String local = teclado.nextLine();

                habitante = new Explorador(
                    nome, email, password, "Explorador", local
                );
                break;

            default:
                System.out.println("Opcao invalida!");
                return;
        }

        if (sistema.registarUtilizador(habitante)) {

            System.out.println("\nConta de habitante criada com sucesso!");
            System.out.println("Ja pode iniciar sessao.");

            guardarSistema();

        } else {
            System.out.println("Nao foi possivel criar a conta.");
        }
    }

    private static void criarContaGestor() {

        System.out.println("\n===== CRIAR CONTA DE GESTOR =====");

        System.out.print("Nome completo: ");
        String nome = teclado.nextLine();

        System.out.print("Email: ");
        String email = teclado.nextLine();

        System.out.print("Password: ");
        String password = teclado.nextLine();

        GestorColonia gestor =
                new GestorColonia(nome, email, password);

        if (sistema.registarUtilizador(gestor)) {

            System.out.println("\nConta de gestor criada com sucesso!");
            System.out.println("Ja pode iniciar sessao.");
            System.out.println("Aguarde que o administrador o associe a uma colonia.");

            guardarSistema();

        } else {
            System.out.println("Nao foi possivel criar a conta.");
        }
    }

    
private static void iniciarSessao() {

    System.out.println("\n===== INICIAR SESSAO =====");

    System.out.print("Email: ");
    String email = teclado.nextLine();

    System.out.print("Password: ");
    String password = teclado.nextLine();

    Utilizador utilizador =
            sistema.autenticarUtilizador(email, password);

    if (utilizador == null) {
        System.out.println("Email ou password incorretos!");
        return;
    }

    System.out.println("\nBem-vindo, " + utilizador.getNome() + "!");

    int opcao;

    do {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1 - Aceder ao meu menu");
        System.out.println("2 - Editar os meus dados");
        System.out.println("0 - Terminar sessao");
        System.out.print("Opcao: ");

        opcao = Leitura.lerInteiro(teclado);

        switch (opcao) {

            case 1:

                if (utilizador instanceof AdminColonia) {

                    MenuAdmin menu = new MenuAdmin(sistema, teclado);
                    menu.mostrarMenu((AdminColonia) utilizador);

                } else if (utilizador instanceof GestorColonia) {

                    MenuGestor menu = new MenuGestor( teclado);
                    menu.mostrarMenu((GestorColonia) utilizador);

                } else if (utilizador instanceof Habitante) {

                    MenuHabitante menu = new MenuHabitante(teclado);
                    menu.mostrarMenu((Habitante) utilizador);
                }

                guardarSistema();
                break;

            case 2:

                MenuUtilizador menuUtilizador =
                        new MenuUtilizador(teclado);

                menuUtilizador.editarDados(utilizador);

                guardarSistema();
                break;

            case 0:
                System.out.println("Sessao terminada.");
                break;

            default:
                System.out.println("Opcao invalida!");
        }

    } while (opcao != 0);

    guardarSistema();
    }

}
