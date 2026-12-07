package exerciciosemsala;

import java.util.Scanner;
public class Ex18 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero1, numero2;

        System.out.println("Digite o primeiro número:");
        numero1 = entrada.nextInt();

        System.out.println("Digite o segundo número:");
        numero2 = entrada.nextInt();

        if (numero1 > numero2) {
            System.out.println("O primeiro número é maior");
        } else if (numero2 > numero1) {
            System.out.println("O segundo número é maior");
        } else {
            System.out.println("Os números são iguais");
        }

        entrada.close();
    }
}
