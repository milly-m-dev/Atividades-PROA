programa {
  funcao inicio() {
    inteiro numero1
        inteiro numero2

        escreva("Digite o primeiro número: ")
        leia(numero1)

        escreva("Digite o segundo número: ")
        leia(numero2)

        escreva("\nSoma: ", numero1 + numero2)
        escreva("\nSubtração: ", numero1 - numero2)
        escreva("\nMultiplicação: ", numero1 * numero2)

        se (numero2 != 0)
        {
            escreva("\nDivisão: ", numero1 / numero2)
        }
        senao
        {
            escreva("\nNão é possível dividir por zero.")
  }
}
}
