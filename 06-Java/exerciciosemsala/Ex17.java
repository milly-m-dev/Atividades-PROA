package exerciciosemsala;

import java.util.Scanner;
public class Ex17 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int idade;

        System.out.println("Digite sua idade:");
        idade = entrada.nextInt();

        if (idade >= 0 && idade <= 11) {
            System.out.println("Criança");
        } else if (idade <= 17 && idade >= 12) {
            System.out.println("Adolescente");
        } else if (idade <= 59 && idade >= 18) {
            System.out.println("Adulto");
        } else if (idade >= 60) {
            System.out.println("Idoso");
        } else {
            System.out.println("Idade inválida");
        }

        entrada.close();
    }
}
