package exerciciosemsala;

import java.util.Scanner;
public class Ex14 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int anos, meses, dias, totalDias;

        System.out.println("Digite sua idade em anos:");
        anos = entrada.nextInt();

        System.out.println("Digite os meses:");
        meses = entrada.nextInt();

        System.out.println("Digite os dias:");
        dias = entrada.nextInt();

        totalDias = (anos * 365) + (meses * 30) + dias;

        System.out.println("Total de dias: " + totalDias);

        entrada.close();
    }
}
