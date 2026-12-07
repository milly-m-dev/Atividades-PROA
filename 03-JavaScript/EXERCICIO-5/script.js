function buscaBinariaComContador(lista, nomeProcurado) {
  let inicio = 0;
  let fim = lista.length - 1;
  
  // 1. Criamos a variável para contar as perguntas/tentativas 
  let perguntas = 0; 

  while (inicio <= fim) {
    // A cada volta no laço, somamos 1 pergunta
    perguntas++; 

    // Achar o meio 
    let meio = Math.floor((inicio + fim) / 2);

    // Encontrou o nome? 
    if (lista[meio] === nomeProcurado) {
      return `Nome encontrado em ${perguntas} pergunta(s)!`;
    }

    // O nome está depois do meio no alfabeto? 
    if (nomeProcurado > lista[meio]) {
      inicio = meio + 1; // Descartamos a esquerda
    } 
    // O nome está antes do meio? 
    else {
      fim = meio - 1; // Descartamos a direita
    }
  }

  return `Nome não encontrado após ${perguntas} perguntas.`;
}

//  Criando a lista com 16 nomes ordenados:
const listaDoProfessor = [
  "Amanda", "Ana", "Bruno", "Caio", "Daniel", "Diego", "Eduardo", "Elena",
  "Felipe", "Gabriel", "Helena", "Igor", "Juliana", "Leonardo", "Mariana", "Pedro"
];

//  Testando com um nome da lista:
console.log(buscaBinariaComContador(listaDoProfessor, "Pedro")); 
// Saída: Nome encontrado em 4 pergunta(s)!


//let perguntas = 0;: Criamos a variável no início para guardar o número de tentativas.

//perguntas++;: Logo que o algoritmo entra no while e faz uma comparação (ou seja, faz uma "pergunta"), nós somamos 1 ao contador.

//return ...: No final, retornamos o resultado mostrando a quantidade exata de perguntas acumuladas!