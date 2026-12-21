package frontend;

import java.util.Scanner;

public class Leitura{

    public static int lerInteiro(Scanner teclado){//static para chamar mos o metodo sem criar objeto

        while (true){//repete-se ate receber um valor valido

            String valor = teclado.nextLine().trim();//le a linha e remove os espaços de inicio e fim

            try {
                return Integer.parseInt(valor);//converte a string para inteiro se nao conseguir converter lança exceçao 

            } catch (NumberFormatException e){
                System.out.println("Erro: introduza um numero inteiro valido.");
                System.out.print("Tente novamente: ");
            }
        }
    }
}
