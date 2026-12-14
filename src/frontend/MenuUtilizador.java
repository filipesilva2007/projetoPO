
package frontend;

import java.util.Scanner;
import backend.Utilizador;

public class MenuUtilizador {

    private Scanner teclado;

    public MenuUtilizador(Scanner teclado) {
        this.teclado = teclado;
    }

    public void editarDados(Utilizador utilizador) {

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

    private void alterarNome(Utilizador utilizador) {

        System.out.print("Novo nome: ");
        String novoNome = teclado.nextLine();

        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("O nome nao pode estar vazio.");
            return;
        }

        utilizador.setNome(novoNome);

        System.out.println("Nome alterado com sucesso!");
    }

    private void alterarPassword(Utilizador utilizador) {

        System.out.print("Nova password: ");
        String novaPassword = teclado.nextLine();

        if (novaPassword == null || novaPassword.trim().isEmpty()) {
            System.out.println("A password nao pode estar vazia.");
            return;
        }

        utilizador.setPassword(novaPassword);

        System.out.println("Password alterada com sucesso!");
    }
}
