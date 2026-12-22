package frontend;

import java.util.Scanner;//ler dados introduzidos pelo utilizador

import backend.AdminColonia;
import backend.Cientista;
import backend.Engenheiro;
import backend.Explorador;
import backend.GestorColonia;
import backend.Habitante;
import backend.Persistencia;
import backend.Sistema;
import backend.Utilizador;

public class Main{

    private static Scanner teclado;// Scanner partilhado pelos vários métodos da classe para ler dados do teclado
    private static Sistema sistema;//contem os dados das colonias e utilizadores

    public static void main(String[] args){

        teclado = new Scanner(System.in);//inicializa o scanner
        carregarSistema();//carrega os dados so sistema

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE COLONIAS ESPACIAIS =====");

            if (!existeAdministrador()){//na primeira seção vai aparecer apenas opçao de criar um administrador

                System.out.println("Ainda nao existe administrador.");
                System.out.println("1 - Criar primeiro administrador");
                System.out.println("0 - Sair");

            } else{//depois ja tem as opçoes normais de criar habitante ou gestor

                System.out.println("1 - Iniciar sessao");
                System.out.println("2 - Criar conta de habitante");
                System.out.println("3 - Criar conta de gestor");
                System.out.println("0 - Sair");
            }

            System.out.print("Opcao: ");
            opcao = Leitura.lerInteiro(teclado);//garantimos que escolheu um inteiro

            if (!existeAdministrador()){//na primeira seçao apenas pode criar conta de admin

                switch (opcao) {
                    case 1:
                        criarPrimeiroAdministrador();
                        break;

                    case 0:
                        guardarSistema();//guarda os dados antes de terminar o programa
                        System.out.println("A sair do sistema...");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }

            } else{

                switch (opcao){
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

        } while (opcao != 0);//aparece o main em ciclo ate a opçao escolhida ser 0 para sair

        teclado.close();//fecha o scanner
    }

    private static void carregarSistema(){

        try {//tenta carregar o sistema que foi guardado anteriormente no ficheiro
            sistema = Persistencia.carregarSistema("sistema.dat");
            System.out.println("Sistema carregado com sucesso!");

        } catch (Exception e){//caso falhe cria um novo sistema
            sistema = new Sistema();
            System.out.println("Foi criado um novo sistema.");
        }
    }

    private static void guardarSistema(){

        try {//tenta guardar os dados atuais no ficheiro
            Persistencia.guardarSistema(sistema, "sistema.dat");
            System.out.println("Dados guardados com sucesso!");

        } catch (Exception e){//caso falhe apresenta a mensagem de erro
            System.out.println("Erro ao guardar os dados: " + e.getMessage());
        }
    }

    private static boolean existeAdministrador(){

        for (Utilizador utilizador : sistema.getListaUtilizadores().getUtilizadores()){//percorre todos os utilizadores da lista de utilizadores

            if (utilizador instanceof AdminColonia){// verifica se o utilizador é administrador da colonia
                return true;
            }
        }

        return false;
    }

    private static void criarPrimeiroAdministrador(){

        System.out.println("\n===== CRIAR PRIMEIRO ADMINISTRADOR =====");

        System.out.print("Nome completo: ");
        String nome = teclado.nextLine();

        System.out.print("Email: ");
        String email = teclado.nextLine();

        System.out.print("Password: ");
        String password = teclado.nextLine();
        
        //Pede os dados ao utilizador e cria um novo admin com os dados introduzidos
        AdminColonia admin = new AdminColonia(nome, email, password);

        if (sistema.registarUtilizador(admin)){//se é verdade que registou o admin da a mensagem de sucesso se nao envia a mensagem de erro

            System.out.println("Administrador criado com sucesso!");
            guardarSistema();

        } else {
            System.out.println("Nao foi possivel criar o administrador.");
        }
    }

    private static void criarContaHabitante(){//pede os dados e cria um novo habitante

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

        int opcao = Leitura.lerInteiro(teclado);

        Habitante habitante = null;

        switch (opcao){

            case 1:
                System.out.print("Area cientifica: ");
                String area = teclado.nextLine();

                habitante = new Cientista(nome, email, password, "Cientista", area);
                break;

            case 2:
                System.out.print("Especialidade tecnica: ");
                String especialidade = teclado.nextLine();

                habitante = new Engenheiro(nome, email, password, "Engenheiro", especialidade);
                break;

            case 3:
                System.out.print("Local de exploracao: ");
                String local = teclado.nextLine();

                habitante = new Explorador(nome, email, password, "Explorador", local);
                break;

            default:
                System.out.println("Opcao invalida!");
                return;
        }

        if (sistema.registarUtilizador(habitante)){// se tudo correu bem, o habitante criado vai entrar na verificaçao de registado e enviar mensagem de sucesso

            System.out.println("\nConta de habitante criada com sucesso!");
            System.out.println("Ja pode iniciar sessao.");

            guardarSistema();//guarda o novo habitante

        } else {
            System.out.println("Nao foi possivel criar a conta.");
        }
    }

    private static void criarContaGestor(){//pede os dados e cria um novo gestor

        System.out.println("\n===== CRIAR CONTA DE GESTOR =====");

        System.out.print("Nome completo: ");
        String nome = teclado.nextLine();

        System.out.print("Email: ");
        String email = teclado.nextLine();

        System.out.print("Password: ");
        String password = teclado.nextLine();

        GestorColonia gestor = new GestorColonia(nome, email, password);

        if (sistema.registarUtilizador(gestor)){//verifica se a criaçao do gestor foi bem sucedida ou não

            System.out.println("\nConta de gestor criada com sucesso!");
            System.out.println("Ja pode iniciar sessao.");
            System.out.println("Aguarde que o administrador o associe a uma colonia.");

            guardarSistema();

        } else {
            System.out.println("Nao foi possivel criar a conta.");
        }
    }

    
private static void iniciarSessao(){

    System.out.println("\n===== INICIAR SESSAO =====");

    System.out.print("Email: ");
    String email = teclado.nextLine();

    System.out.print("Password: ");
    String password = teclado.nextLine();

    // Verifica se o email e a password correspondem a um utilizador registado
    Utilizador utilizador = sistema.autenticarUtilizador(email, password);

    if (utilizador == null){//autenticação falhada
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

        switch (opcao){ 

            case 1://aqui apenas verifica o papel do utilizador que iniciou seção e reencaminha para o respetivo menu

                if (utilizador instanceof AdminColonia){

                    MenuAdmin menu = new MenuAdmin(sistema, teclado);
                    menu.mostrarMenu((AdminColonia) utilizador);

                } else if (utilizador instanceof GestorColonia){

                    MenuGestor menu = new MenuGestor( teclado);
                    menu.mostrarMenu((GestorColonia) utilizador);

                } else if (utilizador instanceof Habitante){

                    MenuHabitante menu = new MenuHabitante(teclado);
                    menu.mostrarMenu((Habitante) utilizador);
                }

                guardarSistema();
                break;

            case 2://aqui encaminha para o menu utilizador onde edita os dados pessoais
                MenuUtilizador menuUtilizador = new MenuUtilizador(teclado);
                menuUtilizador.editarDados(utilizador);//permite ao utilizador aditar os seus dados

                guardarSistema();//guarda as alteraçoes
                break;

            case 0:
                System.out.println("Sessao terminada.");
                break;

            default:
                System.out.println("Opcao invalida!");
        }

    } while (opcao != 0);

    guardarSistema();//guarda o sistema antes de terminar sessão
    }

}
