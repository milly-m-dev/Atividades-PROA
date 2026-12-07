package comandoscondicionais;
import java.util.*;

public class Exemplo_condicionais1 {
    public static void main(String[] args) {
        float n1,n2,n3,n4;

        Scanner nota = new Scanner(System.in);

        System.out.println("entre com a primeira nota:");
        n1 = nota.nextFloat();
        System.out.println("entre com a segunda nota:");
        n2 = nota.nextFloat();
        System.out.println("entre com a terceira nota:");
        n3 = nota.nextFloat();
        System.out.println("entre com a quarta nota:");
        n4 = nota.nextFloat();

        float media = (n1+n2+n3+n4)/4;

        System.out.println("A média das notas é: " + media);

        if(media>=6){
            System.out.println("Aluno aprovado");
        }else if(media >=5){
            System.out.println("Aluno em recuperação");
        }

        else{
            System.out.println("Aluno reprovado");
        }

    }
}
