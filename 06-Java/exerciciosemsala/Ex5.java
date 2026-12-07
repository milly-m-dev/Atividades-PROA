package exerciciosemsala;

import java.util.Scanner;
public class Ex5 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double preco, total;
        int quantidade;

        System.out.println("Digite o preço do produto:");
        preco = entrada.nextDouble();

        System.out.println("Digite a quantidade:");
        quantidade = entrada.nextInt();

        total = preco * quantidade;

        if (quantidade >10) {
            total = total * 0.90;
        }

        System.out.println("Valor total: R$ " + total);

        entrada.close();

    }
}
