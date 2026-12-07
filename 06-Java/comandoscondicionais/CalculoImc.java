public class CalculoImc {
    public static void main(String[] args) {
        double peso = 70.0;
        double altura = 1.75;
        double imc = peso / (altura * altura);

        System.out.printf("IMC: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc < 25.0) {
            System.out.println("Peso ideal (parabéns)");
        } else if (imc < 30.0) {
            System.out.println("Levemente acima do peso");
        } else if (imc < 35.0) {
            System.out.println("Obesidade grau I");
        } else if (imc < 40.0) {
            System.out.println("Obesidade grau II (severa)");
        } else {
            System.out.println("Obesidade grau III (mórbida)");
        }
    }
}