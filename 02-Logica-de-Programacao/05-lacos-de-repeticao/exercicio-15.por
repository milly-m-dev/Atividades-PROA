programa {
  funcao inicio() {
    real media
        inteiro aprovados = 0

        para (inteiro aluno = 1; aluno <= 5; aluno++)
        {
            escreva("Digite a média do aluno ", aluno, ": ")
            leia(media)

            se (media >= 6)
            {
                aprovados++
            }
        }

        escreva("\nTotal de alunos aprovados: ", aprovados)
  }
}
