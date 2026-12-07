// 1. Criamos a lista com as 3 notas do aluno
const notas = [7, 5, 8];

// 2. [SOMA] Somamos todas as notas da lista
const soma = notas.reduce((acumulador, nota) => acumulador + nota, 0);

// 3. [DIVISÃO] Dividimos a soma pelo total de notas (3)
const media = soma / notas.length;

// 4. [DESISÃO] Verificamos a condição para aprovação
if (media >= 6) {
    console.log("Aprovado");
}else {
    console.log("Reprovado");
}