package pessoa;

public class Pessoa {
    private String nome;
    private  int idade;
    private double peso;
    private String mes;

    public void apresentacao () {
        System.out.println("seu nome é " +nome);
        System.out.println("sua idade é, " +idade);
        System.out.println("seu peso é, " +peso);
        System.out.println("seu mes é, " +mes);

    }

    public Pessoa(String nome, int idade, double peso, String mes) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.mes = mes;
    }
}
