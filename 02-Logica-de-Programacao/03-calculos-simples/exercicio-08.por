programa {
  funcao inicio() {
    // Declarando a variavel
    real base, altura, area
    
    // O comando 'escreva' mostra uma mensagem na tela para o usuário.
    escreva("Digite o valor da base do retangulo: ")
    // O comando 'leia' pega o valor digitado no teclado e guarda dentro da variável.
    leia(base)

    escreva("Digite o valor da altura do retangulo: ")
    leia(altura)

    // area é o valor retangolo que queremos calcular
    area = base * altura

    escreva("\nA área do triangulo é: ", area)
  }
}
