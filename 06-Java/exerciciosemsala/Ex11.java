package exerciciosemsala;
import java.util.Scanner;
public class Ex11 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double numero1, numero2, numero3, media;

        System.out.println("Digite o primeiro número:");
        numero1 = entrada.nextDouble();

        System.out.println("Digite o segundo número:");
        numero2 = entrada.nextDouble();

        System.out.println("Digite o terceiro número:");
        numero3 = entrada.nextDouble();

        media = (numero1 + numero2 + numero3) / 3;

        System.out.println("Média: " + media);

        entrada.close();
    }
}
