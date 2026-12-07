package exerciciosemsala; //Nome do pacote criado

import java.util.Scanner; // Importa a ferramenta de entrada de dados

public class Ex1 { // Cria a classe do programa
    public static void main(String[] args) { //É onde o programa começa a executar

        Scanner entrada = new Scanner(System.in); //Prepara o programa para receber informações

        int numero1, numero2; // int é ulilizado para numeros inteiro

        System.out.println("Digi0te o primeiro número:"); // S.o.p Exibe uma informação na tela
        numero1 = entrada.nextInt();

        System.out.println("Digite o segundo número:");
        numero2 = entrada.nextInt();

        System.out.println("Soma: " + (numero1 + numero2));
        System.out.println("Subtração: " + (numero1 - numero2));
        System.out.println("Multiplicação: " + (numero1 * numero2));

        if (numero2 !=0) { //if verifica se o segundo número é diferente de zero
            System.out.println("Divisão: " + ((double) numero1 / numero2)); // double é usado para numeros com casas decimais
        } else {
            System.out.println("Não é posivel dividir por zero.");
        }
        entrada.close(); //Finaliza a entrada de Dados OBS: Quando é usado Scaner, é importante lembrar que usamos pontos para representar casas decimais nos numeros como 10.50
    }
}
