// 1. SETUP (Ingredientes e Estado Inicia)

let aguaFerveu = false; // Booleano sim ou não
let tempoDeCozimento = 0; // em minutos
let prefereComCaldo = true; // Decisão do usuário (true para caldo, false para seco)

console.log("INÍCIO: Pegando os ingredientes...");
console.log(" Colocando a água na panela e ligando o fogo.");


// 2. AUTOMAÇÃO / REPETIÇÃO (Loop do Fervimento)
// Enquanto a água NÃO ferver, continue esperando

while (aguaFerveu === false) {
  console.log("Água ainda não ferveu... esperando 1 minuto.");
  
  // Simulando que a água ferveu após a espera
  aguaFerveu = true; 
}

console.log("A água ferveu!");


// 3. EXECUÇÃO EM SEQUÊNCIA (Cozimento)

console.log(" Colocando o macarrão na panela.");

while (tempoDeCozimento < 3) {
  tempoDeCozimento++;
  console.log(` Cozinhando... minuto ${tempoDeCozimento} de 3.`);
}


// 4. CAMINHOS / DECISÕES (Tempero & Estilo)

if (prefereComCaldo === true) {
  console.log(" Adicionando o tempero direto no caldo quente.");
} else {
  console.log("Escorrendo a água antes de misturar o tempero.");
}


// 5. ENCERRAMENTO

console.log("Servir no prato.");
console.log("FIM: Miojo pronto para comer!");