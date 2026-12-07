// Definimos o número fixo da tabuada que queremos calcular
let numero = 7;

for (
    let contador = 1;      // nício: A variável de controle começa valendo 1
    contador <= 10;        // Condição: O loop continua ENQUANTO o contador for menor ou igual a 10
    contador = contador + 1 // Aumento: A cada volta, somamos +1 ao contador
) {
    // A cada repetição, esta linha imprime a conta com o valor atual do contador
    console.log(numero + " x " + contador + " = " + (numero * contador));
}