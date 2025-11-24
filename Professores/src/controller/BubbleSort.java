package controller;

import model.Professor;

public class BubbleSort {
    
    public BubbleSort() {
        super();
    }
    
    public Professor[] bubbleSort(Professor[] vetor) {
        int tamanho = vetor.length;

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho - 1; j++) {
                
                // compara pela pontuação do professor
                if (vetor[j].getPontuacao() < vetor[j + 1].getPontuacao()) {
                    
                    // troca normal, igual ao int
                    Professor aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                }
            }
        }
        return vetor;
    }
}
