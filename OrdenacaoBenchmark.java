import java.io.*;
import java.util.*;

public class OrdenacaoBenchmark {

    public static void main(String[] args) throws IOException {
        int[] tamanhos = new int[15];
        for (int i = 0; i < tamanhos.length; i++) {
            tamanhos[i] = (i + 1) * 10000;
        }

        // Criar arquivo CSV detalhado
        PrintWriter writer = new PrintWriter(new FileWriter("tempos_detalhados.csv"));
        writer.println("Tamanho,Algoritmo,Execucao,Tempo(ns)");

        for (int tamanho : tamanhos) {
            int[] original = gerarNumerosAleatorios(tamanho);

            // Warm-up
            for (int i = 0; i < 10; i++) {
                insertionSort(Arrays.copyOf(original, original.length));
                mergeSort(Arrays.copyOf(original, original.length));
            }

            // Insertion Sort
            for (int exec = 1; exec <= 30; exec++) {
                int[] copia = Arrays.copyOf(original, original.length);
                long inicio = System.nanoTime();
                insertionSort(copia);
                long fim = System.nanoTime();
                long tempo = fim - inicio;
                writer.printf("%d,InsertionSort,%d,%d%n", tamanho, exec, tempo);
            }

            // Merge Sort
            for (int exec = 1; exec <= 30; exec++) {
                int[] copia = Arrays.copyOf(original, original.length);
                long inicio = System.nanoTime();
                mergeSort(copia);
                long fim = System.nanoTime();
                long tempo = fim - inicio;
                writer.printf("%d,MergeSort,%d,%d%n", tamanho, exec, tempo);
            }
        }

        writer.close();
        System.out.println("Arquivo 'tempos_detalhados.csv' gerado com sucesso.");
    }

    // Geração dos números aleatórios únicos
    private static int[] gerarNumerosAleatorios(int tamanho) {
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < tamanho; i++) {
            lista.add(i);
        }
        Collections.shuffle(lista);
        return lista.stream().mapToInt(i -> i).toArray();
    }

    // Algoritmo Insertion Sort
    private static void insertionSort(int[] vetor) {
        for (int i = 1; i < vetor.length; i++) {
            int chave = vetor[i];
            int j = i - 1;
            while (j >= 0 && vetor[j] > chave) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = chave;
        }
    }

    // Algoritmo Merge Sort
    private static void mergeSort(int[] vetor) {
        if (vetor.length <= 1) return;
        mergeSort(vetor, 0, vetor.length - 1);
    }

    private static void mergeSort(int[] vetor, int esquerda, int direita) {
        if (esquerda < direita) {
            int meio = (esquerda + direita) / 2;
            mergeSort(vetor, esquerda, meio);
            mergeSort(vetor, meio + 1, direita);
            merge(vetor, esquerda, meio, direita);
        }
    }

    private static void merge(int[] vetor, int esquerda, int meio, int direita) {
        int n1 = meio - esquerda + 1;
        int n2 = direita - meio;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(vetor, esquerda, L, 0, n1);
        System.arraycopy(vetor, meio + 1, R, 0, n2);

        int i = 0, j = 0, k = esquerda;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                vetor[k++] = L[i++];
            } else {
                vetor[k++] = R[j++];
            }
        }

        while (i < n1) {
            vetor[k++] = L[i++];
        }

        while (j < n2) {
            vetor[k++] = R[j++];
        }
    }
}