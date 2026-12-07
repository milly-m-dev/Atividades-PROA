package exerciciosemsala;

import java.util.Scanner;
public class Ex2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double raio, area, perimetro;

        System.out.println("Digite o raio:");
        raio = entrada.nextDouble();

        area = Math.PI * raio * raio;
        perimetro = 2 * Math.PI * raio;

        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);

        entrada.close();
    }
}
