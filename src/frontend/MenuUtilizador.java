package frontend;

import java.util.Scanner;
import backend.Utilizador;

public class MenuUtilizador{

    private Scanner teclado;//ler dados introduzidos pelo utilizador 

    public MenuUtilizador(Scanner teclado){
        this.teclado = teclado;
    }

    public void editarDados(Utilizador utilizador){// o metodo recebe o utilizador que pretende alterar os seus dados, assim alteramos
        //diretamente os dados do utilizador

        int opcao;

        do {
            System.out.println("\n===== EDITAR OS MEUS DADOS =====");
            System.out.println("Nome atual: " + utilizador.getNome());
            System.out.println("Email: " + utilizador.getEmail());

            System.out.println("\n1 - Alterar nome");
            System.out.println("2 - Alterar password");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");

            opcao = Leitura.lerInteiro(teclado);

            switch (opcao) {

                case 1:
                    alterarNome(utilizador);
                    break;

                case 2:
                    alterarPassword(utilizador);
                    break;

                case 0:
                    System.out.println("A voltar ao menu anterior...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void alterarNome(Utilizador utilizador){

        System.out.print("Novo nome: ");
        String novoNome = teclado.nextLine();

        if (novoNome == null || novoNome.trim().isEmpty()){// verifica se o novo nome é nulo ou esta em branco
            System.out.println("O nome nao pode estar vazio.");
            return;
        }

        utilizador.setNome(novoNome);//altera o nome

        System.out.println("Nome alterado com sucesso!");
    }

    private void alterarPassword(Utilizador utilizador){

        System.out.print("Nova password: ");
        String novaPassword = teclado.nextLine();//le a password introduzida 

        if (novaPassword == null || novaPassword.trim().isEmpty()){//verifica se a password não é nula ou esta vazia
            System.out.println("A password nao pode estar vazia.");
            return;
        }

        utilizador.setPassword(novaPassword);//altera a password

        System.out.println("Password alterada com sucesso!");
    }
}
