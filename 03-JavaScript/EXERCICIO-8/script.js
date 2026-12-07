function calcularTrocoExercicio() {
  const valorPago = 100.00;
  const valorCompra = 47.00;
  
  // M - Moedas e notas ordenadas SEMPRE da maior para a menor
  const cedulasEMoedas = [50, 20, 10, 5, 2, 1, 0.50, 0.25, 0.10, 0.05];
  
  // Calculamos o troco inicial necessário
  let trocoRestante = valorPago - valorCompra; // R$ 53.00
  
  // Guardamos os detalhes do que entregamos
  let totalItensEntregues = 0;

  console.log(`Troco total a entregar: R$ ${trocoRestante.toFixed(2)}`);

  // Percorremos cada nota/moeda da lista
  for (let item of cedulasEMoedas) {
    
    // A - Abocanhar/Subtrair a maior nota/moeda enquanto ela couber no troco
    while (trocoRestante >= item) {
      console.log(`Entregou: R$ ${item.toFixed(2)}`);
      
      // I - Iterar a subtração do troco restante
      // (Uso do Math.round para evitar imprecisão com números decimais em JS)
      trocoRestante = Math.round((trocoRestante - item) * 100) / 100;
      
      totalItensEntregues++;
    }
    
    // O - Olhar a próxima nota/moeda acontece automaticamente no loop 'for'
  }

  // R - Restar zero: processo concluído!
  console.log(`Total de notas/moedas usadas: ${totalItensEntregues}`);
}

calcularTrocoExercicio();