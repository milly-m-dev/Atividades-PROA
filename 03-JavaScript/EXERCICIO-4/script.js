function bubbleSort() {
        const lista = [7, 2, 9, 1, 5];

        for (let i = 0; i < lista.length; i++) {
            for (let j = 0; j < lista.length; j++) {
                if (lista[j] > lista[j + 1]) {
                    let temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
        console.log("Lista ordenada: " + lista);
    }