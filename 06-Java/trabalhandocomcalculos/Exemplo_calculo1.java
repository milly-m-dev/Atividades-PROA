package trabalhandocomcalculos;

import java.util.Scanner;

public class Exemplo_calculo1 {
    public static void main(String[] args) {
        int numero1;
        int numero2;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu primeiro numero");
        numero1 = entrada.nextInt();
        System.out.println("Digite seu segundo numero");
        numero2 = entrada.nextInt();


                int soma = numero1 + numero2;


        System.out.println("O resultado da soma é:" + soma);

    }
}
