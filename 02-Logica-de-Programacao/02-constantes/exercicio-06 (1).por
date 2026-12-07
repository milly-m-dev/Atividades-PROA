programa {
  funcao inicio() {
    real preco
        real valorDesconto
        real precoFinal

        escreva("Digite o preço do produto: ")
        leia(preco)

        valorDesconto = preco * DESCONTO
        precoFinal = preco - valorDesconto

        escreva("Valor com desconto: R$ ", precoFinal)
  }
}
