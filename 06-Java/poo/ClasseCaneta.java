package poo;

public class ClasseCaneta {
    String cor; /* Textos*/
    String marca;
    String tipo; //
    String material;
    int carga; // Numeros inteiros
    float ponta; //
    boolean tampada; // Verdadeiro ou falso
    double preço; // Numeros com casas decimais

    // metodo void é "sem retorno"
    void escrever(){ //
        if(carga > 0 && tampada == false) { // if Verifica uma condiçaõ
            System.out.println("A caneta está escrevendo! uhhu!!"); // System.out.println() Exibe uma informação na tela
        }else{ // else Executa outra possibilidade
            System.out.println("Não consigo escrever a caneta está sem carga ou está tampada");
        }
    }

    void rabiscar(){
        if(carga > 0 && tampada == false) {
            System.out.println("A caneta está rabiscando! uhhu!!");
        }else{
            System.out.println("Não consigo rabiscar a caneta está sem carga ou está tampada");
        }
    }

    void tampar(){
        tampada = true;
    }

    void destampar(){
        tampada = false;
    }

    void estado(){
        System.out.println("Esta caneta é da marca : " + marca);
        System.out.println("Esta caneta é da cor : " + cor);
        System.out.println("Esta caneta é do tipo : " + tipo);
        System.out.println("Esta caneta é feita de : " + material);
        System.out.println("Esta caneta esta com a carga em: " + carga +"%");
        System.out.println("Esta caneta tem a ponta: " + ponta);
        System.out.println("O preço dessa caneta é: " + preço);
        System.out.println("Esta caneta está tampada? " + tampada);
    }

}



