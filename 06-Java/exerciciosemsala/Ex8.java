package exerciciosemsala;

import java.util.Scanner;
public class Ex8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero1, numero2, auxiliar;

        System.out.println("Digite o primeiro número:");
        numero1 = entrada.nextInt();

        System.out.println("Digite o segundo número:");
        numero2 = entrada.nextInt();

        auxiliar = numero1;
        numero1 = numero2;
        numero2 = auxiliar;

        System.out.println("Primeiro número: " + numero1);
        System.out.println("Segundo número: " + numero2);

        entrada.close();
    }
}
