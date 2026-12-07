package exerciciosemsala;

import java.util.Scanner;
public class Ex9 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double deposito, taxa, montante;

        System.out.println("Digite o depósito mensal:");
        deposito = entrada.nextDouble();

        System.out.println("Digite a taxa de juros mensal (%):");
        taxa = entrada.nextDouble();

        taxa = taxa / 100;

        montante = 0;

        for (int i = 1; i <= 12; i++) {
            montante = montante * (1 + taxa) + deposito;
        }

        System.out.println("Montante após 12 meses: R$ " + montante);

        entrada.close();
    }
}
