package exerciciosemsala;

import java.util.Scanner;
public class Ex12 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double peso, altura, imc;

        System.out.println("Digite seu peso:");
        peso = entrada.nextDouble();

        System.out.println("Digite sua altura:");
        altura = entrada.nextDouble();

        imc = peso / (altura * altura);

        System.out.println("Seu IMC é: " + imc);

        entrada.close();
    }
}
