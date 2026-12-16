package frontend;

import java.util.Scanner;

public class Leitura {

    public static int lerInteiro(Scanner teclado) {

        while (true) {

            String valor = teclado.nextLine().trim();

            try {
                return Integer.parseInt(valor);

            } catch (NumberFormatException e) {
                System.out.println("Erro: introduza um numero inteiro valido.");
                System.out.print("Tente novamente: ");
            }
        }
    }
}
