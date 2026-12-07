// 1.  VARIÁVEIS (Entrada de Dados)
// O prompt() abre uma janelinha para o usuário digitar, e o parseFloat() transforma em número
let numero1 = parseFloat(prompt("Digite o primeiro número:"));
let numero2 = parseFloat(prompt("Digite o segundo número:"));
let operacao = prompt("Digite a operação (+, -, *, /):");

// 2.  DECISÃO (A Catraca de Opções)
if (operacao === "+") {
    //  Caminho da Soma
    console.log("Resultado: " + (numero1 + numero2));
} 
else if (operacao === "-") {
    //  Caminho da Subtração
    console.log("Resultado: " + (numero1 - numero2));
} 
else if (operacao === "*") {
    //  Caminho da Multiplicação
    console.log("Resultado: " + (numero1 * numero2));
} 
else if (operacao === "/") {
    //  Caminho da Divisão
    
    //  CASO ESPECIAL: Verificação de segurança para divisão por zero
    if (numero2 === 0) {
        console.log("Erro: Não é possível dividir por zero!");
    } else {
        console.log("Resultado: " + (numero1 / numero2));
    }
} 
else {
    //  Caso o usuário digite um caractere inválido
    console.log("Erro: Operação inválida!");
}