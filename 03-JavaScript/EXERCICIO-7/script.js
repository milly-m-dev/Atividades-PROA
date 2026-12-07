// 1. LISTA DE NUMEROS
let listaNumeros = [3, 8, 12, 7, 4, 9, 15, 6, 2, 11];

// 2. C - CONTADORES ZERADOS
let quantidadePares = 0;
let quantidadeImpares = 0;

// 3. O - OLHAR ITEM POR ITEM DA LISTA
for (let numero of listaNumeros) {

  // 4. P - PERGUNTA: O NÚMERO É PAR?
  // O símbolo % calcula o resto da divisão. Se numero % 2 for 0, ele é par.
  if (numero % 2 === 0) {
    
    // 5. S - SOMAR +1 NO CONTADOR DE PARES
    quantidadePares++;

  } else {

    // 5. S - SOMAR +1 NO CONTADOR DE ÍMPARES
    quantidadeImpares++;

  }
}

// 6. RESULTADO FINAL
console.log("Quantidade de pares: " + quantidadePares);     // Exibe: 5
console.log("Quantidade de ímpares: " + quantidadeImpares); // Exibe: 5

/* Auxilio para a memorização da estrutura do código: C.O.P.S.

- Contador zerado ( let c = 0)
- Olha todos os itens (for)
- Pergunta/Filtro (if)
- Somar mais um (c++)

*/