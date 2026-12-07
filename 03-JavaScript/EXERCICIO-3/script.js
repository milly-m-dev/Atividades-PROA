// Teste 1: Chovendo e COM guarda-chuva
let chovendo = true;
let tenhoGuardaChuva = true;
if (chovendo && tenhoGuardaChuva) {
  console.log("Resultado: Saio de casa!"); // Executa este!
} else {
  console.log("Resultado: Fico em casa.");
}

// Teste 2: Chovendo e SEM guarda-chuva
chovendo = true;
tenhoGuardaChuva = false;
if (chovendo && tenhoGuardaChuva) {
  console.log("Resultado: Saio de casa!");
} else {
  console.log("Resultado: Fico em casa."); // Executa este!
}

// Teste 3: NÃO chovendo e COM guarda-chuva
chovendo = false;
tenhoGuardaChuva = true;
if (chovendo && tenhoGuardaChuva) {
  console.log("Resultado: Saio de casa!");
} else {
  console.log("Resultado: Fico em casa."); // Executa este!
}

// 1. DECLARAÇÃO DAS VARIÁVEIS DE ENTRADA
// Teste 4: NÃO chovendo e SEM guarda-chuva

// Definimos as condições iniciais (pode alterar para true ou false para testar)
chovendo = false; // Indica se está chovendo no momento
tenhoGuardaChuva = false; // Indica se estou com o guarda-chuva

// 2. REGRA DE DECISÃO (ESTRUTURA CONDICIONAL)
// Usamos o operador && (E).
// O código só entra no bloco 'if' se as DUAS condições forem verdadeiras (true).

if (chovendo && tenhoGuardaChuva) {
    // Executa apenas quando: chovendo === true E tenhoGuardaChuva === true
  console.log("Resultado: Saio de casa!");
} else {
    // Executado em qualquer outro caso (se faltar chuva oub faltar guarda-chuva)
  console.log("Resultado: Fico em casa."); // Executa este!
}