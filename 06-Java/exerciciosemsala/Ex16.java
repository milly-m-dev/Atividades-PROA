package exerciciosemsala;

import java.util.Scanner;
public class Ex16 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;

        System.out.println("Digite um número:");
        numero = entrada.nextInt();

        if (numero > 0) {
            System.out.println("Número positivo");
        } else if (numero < 0) {
            System.out.println("Número negativo");
        } else {
            System.out.println("O número é zero");
        }

        entrada.close();
    }
}
