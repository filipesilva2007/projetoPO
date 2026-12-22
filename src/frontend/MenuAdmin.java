package frontend;

import java.util.Scanner;

import backend.Sistema;
import backend.AdminColonia;
import backend.Colonia;
import backend.Utilizador;
import backend.Habitante;
import backend.GestorColonia;

public class MenuAdmin {

    private Sistema sistema;//carregar os dados do sistema
    private Scanner teclado;//ler do teclado

    public MenuAdmin(Sistema sistema, Scanner teclado) {
        this.sistema = sistema;
        this.teclado = teclado;
    }

    public void mostrarMenu(AdminColonia admin){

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

            switch (opcao){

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
    private void criarColonia(){

        System.out.println("\n===== CRIAR COLONIA =====");

        System.out.print("Nome da colonia: ");
        String nome = teclado.nextLine();

        System.out.print("Planeta: ");
        String planeta = teclado.nextLine();

        Colonia colonia = new Colonia(nome, planeta);//construimos a colonia e vamos fazer as verificaçoes a seguir

        if (sistema.adicionarColonia(colonia)){//chamamos o metodo da classe Sistema para verificar se a colonia esta bem preenchida
            System.out.println("Colonia criada com sucesso!");
        } else {
            System.out.println("Nao foi possivel criar a colonia.");
        }
    }

    // 2 - Listar colonias
    private void listarColonias(){

        System.out.println("\n===== LISTA DE COLONIAS =====");

        if (sistema.getColonias().isEmpty()){
            System.out.println("Nao existem colonias registadas.");
            return;
        }

        for (Colonia colonia : sistema.getColonias()){//percorre e lista todas as colonias
            System.out.println(colonia);
        }
    }

    // 3 - Remover colonia
    private void removerColonia(){

        listarColonias();//lista de colonias

        if (sistema.getColonias().isEmpty()){//verifica se existem colonias 
            return;
        }

        System.out.print("\nID da colonia a remover: ");
        int id = Leitura.lerInteiro(teclado);

        if (sistema.removerColonia(id)){//chama o metodo removerColonia da classe Sistema
            System.out.println("Colonia removida com sucesso!");
        } else {
            System.out.println("Nao foi possivel remover a colonia.");
            System.out.println("Verifique se existe e se nao tem elementos associados.");
        }
    }

    // 4 - Associar habitante a colonia
    private void associarHabitante(){

        System.out.println("\n===== ASSOCIAR HABITANTE =====");

        listarColonias();//mostra as colonias

        if (sistema.getColonias().isEmpty()){
            return;
        }

        System.out.print("\nID da colonia: ");//id da colonia a que se vai associar
        int idColonia = Leitura.lerInteiro(teclado);

        System.out.print("Email do habitante: ");
        String email = teclado.nextLine();

        Utilizador utilizador = sistema.procurarUtilizadorPorEmail(email);//procura o email no sistema

        if (!(utilizador instanceof Habitante)){// vemos se é um habitante
            System.out.println("Habitante nao encontrado.");
            return;
        }

        if (sistema.adicionarHabitanteAColonia(idColonia, email)){//tenta adicionar um habitante á colonia
            System.out.println("Habitante associado com sucesso!");
        } else {
            System.out.println("Nao foi possivel associar o habitante.");
            System.out.println("Verifique se ja pertence a outra colonia.");
        }
    }

    // 5 - Associar gestor a colonia
    private void associarGestor(){

        System.out.println("\n===== ASSOCIAR GESTOR =====");

        listarColonias();//lista as colonias

        if (sistema.getColonias().isEmpty()){
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Leitura.lerInteiro(teclado);

        System.out.print("Email do gestor: ");
        String email = teclado.nextLine();

        Utilizador utilizador = sistema.procurarUtilizadorPorEmail(email);//guarda o utilizador com o email pertendido

        if (!(utilizador instanceof GestorColonia)){//verifica se o utilizador é mesmo um gestor
            System.out.println("Gestor nao encontrado.");
            return;
        }

        if (sistema.adicionarGestorAColonia(idColonia, email)){//tenta associar o gestor á colonia 
            System.out.println("Gestor associado com sucesso!");
        } else {
            System.out.println("Nao foi possivel associar o gestor.");
            System.out.println("Verifique se ja pertence a outra colonia.");
        }
    }

    // 6 - Remover habitante de colonia
    private void removerHabitante(){

        System.out.println("\n===== REMOVER HABITANTE DA COLONIA =====");

        listarColonias();//lista as colonias

        if (sistema.getColonias().isEmpty()){
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Leitura.lerInteiro(teclado);
        //indicamos a colonia
        System.out.print("Email do habitante: ");
        String email = teclado.nextLine();
        //indicamos o email do habitante
        if (sistema.removerHabitanteDaColonia(idColonia, email)){// chamamos o metodo da classe Sistema
            System.out.println("Habitante removido da colonia!");
        } else {
            System.out.println("Nao foi possivel remover o habitante.");
        }
    }

    // 7 - Remover gestor de colonia
    private void removerGestor(){

        System.out.println("\n===== REMOVER GESTOR DA COLONIA =====");

        listarColonias();//lista as colonias

        if (sistema.getColonias().isEmpty()){
            return;
        }

        System.out.print("\nID da colonia: ");
        int idColonia = Leitura.lerInteiro(teclado);

        System.out.print("Email do gestor: ");
        String email = teclado.nextLine();

        //guarda o id da colonia e o email do gestor e tenta remover 
        if (sistema.removerGestorDaColonia(idColonia, email)){
            System.out.println("Gestor removido da colonia!");
        } else {
            System.out.println("Nao foi possivel remover o gestor.");
        }
    }

    // 8 - Consultar estatisticas
    private void consultarEstatisticas(){

        System.out.println("\n===== ESTATISTICAS DO SISTEMA =====");

        int totalHabitantes = 0;
        int totalGestores = 0;
        int totalMissoes = 0;
        int missoesConcluidas = 0;

        for (Colonia colonia : sistema.getColonias()){//soma os contadores das colonias atuais

            totalHabitantes += colonia.getHabitantes().size();
            totalGestores += colonia.getGestores().size();
            totalMissoes += colonia.getMissoes().size();
            missoesConcluidas += colonia.calcularMissoesConcluidas();
        }
        //mostramos esses contadores
        System.out.println("Total de colonias: " + sistema.getColonias().size());

        System.out.println("Total de habitantes associados: " + totalHabitantes);

        System.out.println("Total de gestores associados: " + totalGestores);

        System.out.println("Total de missoes: " + totalMissoes);

        System.out.println("Missoes concluidas: " + missoesConcluidas);
    }

    // 9 - Consultar utilizadores por colonia
    private void consultarUtilizadoresPorColonia(){

        System.out.println("\n===== UTILIZADORES POR COLONIA =====");

        if (sistema.getColonias().isEmpty()){
            System.out.println("Nao existem colonias registadas.");
            return;
        }

        for (Colonia colonia : sistema.getColonias()){//percorre a lista de colonias

            System.out.println("\n==================================");
            System.out.println("COLONIA: " + colonia.getNome());
            System.out.println("ID: " + colonia.getId());
            System.out.println("PLANETA: " + colonia.getPlaneta());

            System.out.println("\n--- HABITANTES ---");

            if (colonia.getHabitantes().isEmpty()){
                System.out.println("Nao existem habitantes associados.");
            } else {

                for (Habitante habitante : colonia.getHabitantes()){//mostra os habitantes de cada colonia

                    System.out.println("ID: " + habitante.getIdHabitante());
                    System.out.println("Nome: " + habitante.getNome());
                    System.out.println("Email: " + habitante.getEmail());
                    System.out.println("Profissao: " + habitante.getProfissao());
                    System.out.println("------------------------");
                }
            }

            // Gestores
            System.out.println("\n--- GESTORES ---");

            if (colonia.getGestores().isEmpty()){
                System.out.println("Nao existem gestores associados.");
            } else {

                for (GestorColonia gestor : colonia.getGestores()){//gestores associados a cada colonia

                    System.out.println("ID: " + gestor.getIdGestor());
                    System.out.println("Nome: " + gestor.getNome());
                    System.out.println("Email: " + gestor.getEmail());
                    System.out.println("------------------------");
                }
            }
        }
    }

    // 10 - Consultar utilizadores sem colonia
    private void consultarUtilizadoresSemColonia(){

        System.out.println("\n===== UTILIZADORES SEM COLONIA =====");

        boolean encontrouHabitantes = false;
        boolean encontrouGestores = false;

        // Procurar habitantes sem colonia
        System.out.println("\n--- HABITANTES SEM COLONIA ---");

        for (Utilizador utilizador : sistema.getListaUtilizadores().getUtilizadores()){//percorre os utilizadores registados

            if (utilizador instanceof Habitante){//se o utilizador for um habitante

                Habitante habitante = (Habitante) utilizador;//converte para um habitante

                if (habitante.getColonia() == null){//verifica se nao esta associado a colonia

                    encontrouHabitantes = true;//encontrou pelo menos 1 habitante sem colonia

                    System.out.println("ID: " + habitante.getIdHabitante());
                    System.out.println("Nome: " + habitante.getNome());
                    System.out.println("Email: " + habitante.getEmail());
                    System.out.println("Profissao: " + habitante.getProfissao());
                    System.out.println("------------------------");
                }
            }
        }

        if (!encontrouHabitantes){//ve se não foi encontrado nenhum habitante sem colónia
            System.out.println("Nao existem habitantes sem colonia.");
        }

        // Procurar gestores sem colonia
        System.out.println("\n--- GESTORES SEM COLONIA ---");

        for (Utilizador utilizador : sistema.getListaUtilizadores().getUtilizadores()) {

            if (utilizador instanceof GestorColonia){//ve se o utilizador é um gestor

                GestorColonia gestor = (GestorColonia) utilizador;

                if (gestor.getColonia() == null){//gestores sem colonia

                    encontrouGestores = true;

                    System.out.println("ID: " + gestor.getIdGestor());
                    System.out.println("Nome: " + gestor.getNome());
                    System.out.println("Email: " + gestor.getEmail());
                    System.out.println("------------------------");
                }
            }
        }

        if (!encontrouGestores){
            System.out.println("Nao existem gestores sem colonia.");
        }
    }

    // 11 - Remover utilizador do sistema
private void removerUtilizadorSistema(){

    System.out.println("\n===== REMOVER UTILIZADOR DO SISTEMA =====");

    System.out.print("Email do utilizador: ");
    String email = teclado.nextLine();

    Utilizador utilizador = sistema.procurarUtilizadorPorEmail(email);
    //procuramos o utilizador a remover pelo seu email

    if (utilizador == null){
        System.out.println("Utilizador nao encontrado.");
        return;
    }

    // Apenas permite remover habitantes e gestores
    if (!(utilizador instanceof Habitante) && !(utilizador instanceof GestorColonia)){

        System.out.println("Nao e possivel remover este tipo de utilizador.");
        return;
    }

    System.out.println("Utilizador encontrado: " + utilizador.getNome());

    System.out.print("Tem a certeza que pretende eliminar esta conta? (S/N): ");
    String confirmacao = teclado.nextLine();

    if (!confirmacao.equalsIgnoreCase("S")){//se a confirmaçao for diferente de S entao cancela, senao
        System.out.println("Operacao cancelada.");
        return;
    }

    if (sistema.removerUtilizador(email)){//remove do sistema se nao tiver missoes em curso ou estiver numa colonia
        System.out.println("Utilizador removido definitivamente do sistema!");
    } else {//retira-o da lista de utilizadores, o metodo esta na classe ListaUtilizadores
        System.out.println("Nao foi possivel remover o utilizador.");
        System.out.println("Verifique se ainda pertence a uma colonia ou tem missoes associadas.");
    }
}
}
