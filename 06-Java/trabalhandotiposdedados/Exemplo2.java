package trabalhandotiposdedados;
import java.util.Scanner; //Permite a entrada de dados externos no programa

public class Exemplo2 {
    public static void main(String[] args) {
        String nome;
        int idade;
        float altura;
        float peso;
        double salario;
        boolean formada;

        Scanner info = new Scanner(System.in);

        System.out.println("Digite o seu nome:");
        nome = info.nextLine();

        System.out.println("Digite a sua idade:");
        idade = info.nextInt();

        System.out.println("Digite a sua altura:");
        altura = info.nextFloat();

        System.out.println("Digite o seu peso:");
        peso = info.nextFloat();

        System.out.println("Digite o seu salário:");
        salario = info.nextDouble();

        System.out.println("Digite o seu salário:");
        formada = info.nextBoolean();



        System.out.println("Dados Pessoais");
        System.out.println("Onome é: " + nome);
        System.out.println("A idade é: " + idade + " anos");
        System.out.println("A aultura é: " + altura);
        System.out.println("O peso é: " + peso);
        System.out.println("O salario é: " + salario);
        System.out.println("Superior completo?: " + formada);

    }
}
