programa {
  funcao inicio() {
    real valorCompra
        real desconto
        real valorFinal

        escreva("Digite o valor da compra: R$ ")
        leia(valorCompra)

        se (valorCompra > 200)
        {
            desconto = 0.15
        }
        senao
        {
            desconto = 0.05
        }

        valorFinal = valorCompra - (valorCompra * desconto)

        escreva("Valor final da compra: R$ ", valorFinal)
  }
}
