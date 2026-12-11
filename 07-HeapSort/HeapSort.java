public class HeapSort {
    public static void ordenar(int[] a) {
        // Monta o max-heap de baixo para cima.
        for (int i = a.length/2 - 1; i >= 0; i--) maximizaHeap(a, i, a.length);
        for (int fim = a.length - 1; fim > 0; fim--) {
            trocar(a, 0, fim);
            maximizaHeap(a, 0, fim);
        }
    }
    private static void maximizaHeap(int[] a, int i, int tamanho) {
        // Em vez de chamar a função de novo, desce pelo heap com um laço.
        while (i < tamanho/2) {
            int esq = 2*i+1, dir = 2*i+2, maior = i;
            if (esq < tamanho && a[esq] > a[maior]) maior = esq;
            if (dir < tamanho && a[dir] > a[maior]) maior = dir;
            if (maior == i) break;
            trocar(a, i, maior);
            i = maior;
        }
    }
    private static void trocar(int[] a, int i, int j) {
        int aux = a[i]; a[i] = a[j]; a[j] = aux;
    }
}
