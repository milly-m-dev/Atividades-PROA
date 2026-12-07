package exerciciosemsala;

import java.util.Scanner;
public class Ex3 {
    public static void main(String[]args) {

        Scanner entrada = new Scanner(System.in);

        double base, altura, area;

        System.out.println("Digite a base:");
        base = entrada.nextDouble();

        System.out.println("Digite a altura:");
        altura = entrada.nextDouble();

        area = (base * altura) / 2;

        System.out.println("Área do triangulo: " + area);
        entrada.close();
    }
}
