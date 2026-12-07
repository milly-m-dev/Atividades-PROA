package exerciciosemsala;

import java.util.Scanner;
public class Ex7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double salario, comissao, salarioLiquido;

        System.out.println("Digite o salário base:");
        salario = entrada.nextDouble();

        comissao = salario * 0.05;

        salarioLiquido = salario + comissao;

        System.out.println("Comissão: R$ " + comissao);
        System.out.println("Salário final: R$ " + salarioLiquido);

        entrada.close();
    }
}

