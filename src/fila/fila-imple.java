REMOVER_FINAL(){
    if LISTAR_VAZIA(){
        System.out.println("Estrutura Vazia");
    } else {
        indice = numero_elementos - 1;
        elementos_removido = vetor_elementos[indice];
        numero_elementos = indice;
        return elemento_removido;
    }
}


ADICIONAR_INICIO(e){
    if (LISTA_CHEIA){
        System.out.println("Estrutura Cheia");
    } else{
        for (int indice = numero_elementos; indice >= 1; indice--){
            vetor_elementos[indice] = vetor_elementos[indice - 1];
        }
        vetor_elementos[0] = e;
        numero_elementos = numero_elementos + 1;
    }
}



REMOVER_INICIO(){
    if (LISTA_VAZIA){
        System.out.println("Estrutura Vazia");
    } else {
        elementos_removidos = vetor_elementos[0];
        for (int indice = 1; indice <= numero_elementos - 1; indice++){
            vetor_elementos[indice - 1] = vetor_elementos[indice];
        }
        numero_elementos = numero_elementos - 1;
        return elemento_removido;
    }
}


ADICIONAR_POSICAO(e, i){
    if (LISTA_CHEIA){
        System.out.println("Estrutura Cheia");
    } else {
        if (i <= 0){
            ADICIONAR_INICIO(e);
        } else if (i >= numero_elementos) {
            ADICIONAR_FINAL(e);
        } else {
            for (int indice = numero_elementos; indice  >= i + 1; indice--){
                vetor_elementos[indice] = vetor_elementos[indice - 1];
            }
            vetor_elementos[i] = e;
            numero_elementos  = numero_elementos + 1
        }
    }
}



REMOVER_POSICAO(i) {
    if (LISTA_VAZIA) {
        System.out.println("Estrutura Vazia");
    } else {
        if (i <= 0){
            return REMOVER_INICIO();
        } else if (i <= numeros_elementos) {
            return REMOVER_FINAL();
        } else {
            elementos_removido = vetor_elementos(i);
            for (int indice = 1; indice <= numero_elementos - 2; indice++){

            }

        }
    }

}