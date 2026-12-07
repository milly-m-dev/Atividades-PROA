package exerciciosemsala;

import java.util.Scanner;
public class Ex4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double nota1, nota2, nota3, media;

        System.out.println("Digite a primeira nota:");
        nota1 = entrada.nextDouble();

        System.out.println("Digite a segunda nota:");
        nota2 = entrada.nextDouble();

        System.out.println("Digite a terceira nota:");
        nota3 = entrada.nextDouble();

        media = (nota1 * 2 + nota2 * 3 + nota3 * 5) / 10;

        System.out.println("Média ponderada: " + media);

        entrada.close();

    }
}
