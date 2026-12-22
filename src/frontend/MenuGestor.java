package frontend;

import java.util.Scanner;
import java.time.LocalDate;

import backend.GestorColonia;
import backend.Colonia;
import backend.Habitante;
import backend.Missao;
import backend.Descoberta;
import backend.EstadoMissao;

public class MenuGestor{

    private Scanner teclado;//ler dados introduzidos pelo utilizador

    // Construtor

    public MenuGestor( Scanner teclado){
        
        this.teclado = teclado;
    }

    // Menu principal

    public void mostrarMenu(GestorColonia gestor){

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

            switch (opcao){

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

    private void criarMissao(GestorColonia gestor){

        Colonia colonia = gestor.getColonia();//colonia fica com a colonia do gestor ou null caso ele nao pertenca a nenhuma

        if (colonia == null){
            System.out.println("O gestor não está associado a nenhuma colónia!");
            return;
        }

        System.out.println("\n===== CRIAR MISSÃO =====");

        System.out.print("Designação: ");
        String designacao = teclado.nextLine();

        System.out.print("Objetivo: ");
        String objetivo = teclado.nextLine();

        if (designacao.isBlank() || objetivo.isBlank()){//verifica se o campo é nulo ou esta em branco
            System.out.println("Preencha todos os campos!");
            return;
        }

        Missao missao = new Missao(designacao, objetivo, gestor);

        if (colonia.adicionarMissao(missao)){//adicionarMissao devolve true se funcionar
            System.out.println("Missão criada com sucesso!");
        } else{
            System.out.println("Não foi possível criar a missão!");
        }
    }

    // Listar missões

    private void listarMissoes(GestorColonia gestor){

        Colonia colonia = gestor.getColonia();

        if (colonia == null || colonia.getMissoes().isEmpty()){//se a colonia é nula ou não tem missoes registadas
            System.out.println("Não existem missões registadas.");
            return;
        }

        System.out.println("\n===== MISSÕES DA COLÓNIA =====");

        for (Missao missao : colonia.getMissoes()){//percorre todas as missoes da colonia

            if (missao.getGestorResponsavel() == gestor){//se o gestor for o que nos procuramos, mostramos as missoes associadas
                System.out.println("------------------------------");
                System.out.println(missao);
            }
        }
    }

    // Procurar missão pelo ID

    private Missao procurarMissao(GestorColonia gestor){

        System.out.print("ID da missão: ");
        int id = Leitura.lerInteiro(teclado);

        Colonia colonia = gestor.getColonia();

        if (colonia == null){//gestor não associado a nenhuma colonia
            return null;
        }

        for (Missao missao : colonia.getMissoes()){//percorre as missoes da colonia

            if (missao.getIdMissao() == id && missao.getGestorResponsavel() == gestor){//se o id da missao corresponde 
            // ao que procuramos e o gestor responsavel for o que procuramos mostramos essa missao
                return missao;
            }
        }
        return null;
    }

    // Adicionar participante

    private void adicionarParticipante(GestorColonia gestor){//adicionar participante á missao

        System.out.println("\n===== ADICIONAR PARTICIPANTE =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null){
            System.out.println("Missão não encontrada!");
            return;
        }

        Colonia colonia = gestor.getColonia();//colonia do gestor

        if (colonia.getHabitantes().isEmpty()){//verifica se a colonia esta vazia
            System.out.println("A colónia não tem habitantes!");
            return;
        }

        System.out.println("\nHabitantes da colónia:");

        for (Habitante habitante : colonia.getHabitantes()){//percorre a lista de habitantes da colonia
            System.out.println(habitante.getIdHabitante() + " - " + habitante.getNome());
        }

        System.out.print("ID do habitante: ");
        int idHabitante = Leitura.lerInteiro(teclado);

        Habitante habitanteEscolhido = null;

        for (Habitante habitante : colonia.getHabitantes()){//percorre os habitantes da colonia

            if (habitante.getIdHabitante() == idHabitante){//se o id do habitante que queremos adicionar a missao corresponde a um id existente
                habitanteEscolhido = habitante;//habitanteEscolhido guarda os dados do habitante a adicionar
                break;
            }
        }

        if (habitanteEscolhido == null){
            System.out.println("Habitante não encontrado!");
            return;
        }

        if (missao.adicionarParticipante(habitanteEscolhido)){//Vai ao metodo adicionarParticipante da classe Missao e
        //  tenta adicionar o habitante, se não houver problemas retorna true e então aparece mensagem de sucesso
            System.out.println("Participante adicionado com sucesso!");
        } else {
            System.out.println("Não foi possível adicionar o participante!");
        }
    }

    // Remover participante

    private void removerParticipante(GestorColonia gestor) {

        System.out.println("\n===== REMOVER PARTICIPANTE =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null){//verifica se a missao existe
            System.out.println("Missão não encontrada!");
            return;
        }

        if (missao.getEquipaParticipante().isEmpty()){//verifica se tem participantes
            System.out.println("A missão não tem participantes!");
            return;
        }

        System.out.println("\nParticipantes:");

        for (Habitante habitante : missao.getEquipaParticipante()){//lista os participantes da missão
            System.out.println(habitante.getIdHabitante() + " - " + habitante.getNome());
        }

        System.out.print("ID do habitante: ");
        int idHabitante = Leitura.lerInteiro(teclado);//guarda o id do habitante a remover

        Habitante habitanteEscolhido = null;

        for (Habitante habitante : missao.getEquipaParticipante()){//percorre a equipa participante

            if (habitante.getIdHabitante() == idHabitante){//se o id dos habitantes que percorremos corresponder ao id a retirar 
                habitanteEscolhido = habitante;//guardamos o habitante
                break;
            }
        }

        if (habitanteEscolhido == null){
            System.out.println("Participante não encontrado!");
            return;
        }

        if (missao.removerParticipante(habitanteEscolhido)){//chama o metodo removerParticipante da classe Missao
            System.out.println("Participante removido com sucesso!");
        } else{
            System.out.println("Não foi possível remover o participante!");
        }
    }

    // Registar descoberta

    private void registarDescoberta(GestorColonia gestor){

        System.out.println("\n===== REGISTAR DESCOBERTA =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null){
            System.out.println("Missão não encontrada!");
            return;
        }

        if (missao.getEquipaParticipante().isEmpty()){
            System.out.println("A missão não tem participantes!");
            return;
        }
        //para registar a descoberta a missao tem q existir e ter participantes
        System.out.println("\nParticipantes:");

        for (Habitante habitante : missao.getEquipaParticipante()) {
            System.out.println(habitante.getIdHabitante() + " - " + habitante.getNome());
        }
        //mostramos todos os habitantes e o gestor escolhe o que registou a descoberta para ficar guardado
        System.out.print("ID do responsável: ");
        int idHabitante = Leitura.lerInteiro(teclado);

        Habitante responsavel = null;

        for (Habitante habitante : missao.getEquipaParticipante()){

            if (habitante.getIdHabitante() == idHabitante){
                responsavel = habitante;
                break;
            }
        }
        //percorre a equipa que participou e guarda os dados do habitante que fez a descoberta
        if (responsavel == null){
            System.out.println("Responsável não encontrado na equipa!");
            return;
        }

        System.out.print("Tipo de descoberta: ");
        String tipo = teclado.nextLine();

        System.out.print("Descrição: ");
        String descricao = teclado.nextLine();

        if (tipo.isBlank() || descricao.isBlank()){//garantimos que o tipo e a descriçao nao sao em branco 
            System.out.println("Preencha todos os campos!");
            return;
        }
        //declaramos uma nova descoberta
        Descoberta descoberta = new Descoberta(missao, responsavel, tipo, LocalDate.now(), descricao);
        
        if (missao.adicionarDescoberta(descoberta)){//chamamos o metodo adicionarDescoberta da classe Missao
            System.out.println("Descoberta registada com sucesso!");
        } else {
            System.out.println("Não foi possível registar a descoberta!");
        }
    }

    // Alterar estado da missão

    private void alterarEstadoMissao(GestorColonia gestor){

        System.out.println("\n===== ALTERAR ESTADO =====");

        Missao missao = procurarMissao(gestor);

        if (missao == null){
            System.out.println("Missão não encontrada!");
            return;
        }

        System.out.println("Estado atual: " + missao.getEstado());

        System.out.println("\n1 - PLANEADA");
        System.out.println("2 - EM_CURSO");
        System.out.println("3 - CONCLUIDA");
        System.out.print("Novo estado: ");

        int opcao = Leitura.lerInteiro(teclado);

        switch (opcao){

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

    private void consultarEstatisticas(GestorColonia gestor){//mostra estatisticas gerais do gestor

        System.out.println("\n===== ESTATÍSTICAS =====");

        System.out.println("Gestor: " + gestor.getNome());

        System.out.println("Missões supervisionadas: " + gestor.calcularMissoesSupervisionadas());

        Colonia colonia = gestor.getColonia();

        if (colonia != null){
            System.out.println("Missões concluídas na colónia: " + colonia.calcularMissoesConcluidas());
        }
    }
}
