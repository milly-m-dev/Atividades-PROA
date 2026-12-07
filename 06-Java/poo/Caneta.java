package poo;

public class Caneta {
    public static void main(String[] args){
       ClasseCaneta caneta1 = new ClasseCaneta();

       caneta1.marca = "BIC";
               caneta1.cor = "azul";
                       caneta1.tipo = "hidrográfica";
                       caneta1.material = "plastico";
                       caneta1.carga = 90;
                       caneta1.ponta = 0.3f;
                       caneta1.preço = 5.00;
                       //caneta1.tampada = true;


                       caneta1.destampar();
                       //caneta1.estado();
                       caneta1.escrever();
    }
}
