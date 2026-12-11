public class OrdenacaoHibrida {
    // Escolhi 16 como ponto de partida: em trechos pequenos o InsertionSort
    // tem pouca movimentação e evita novas chamadas recursivas do QuickSort.
    // Não é um limite ótimo comprovado; depende da máquina e dos dados.
    public static final int LIMITE = 16;
    public static void ordenar(int[] a) { quickSort(a, 0, a.length-1); }
    private static void quickSort(int[] a, int p, int r) {
        if (p >= r) return;
        if (r-p+1 <= LIMITE) {
            insertionSort(a, p, r);
            return;
        }
        int q = particiona(a, p, r);
        quickSort(a, p, q-1);
        quickSort(a, q+1, r);
    }
    private static int particiona(int[] a, int p, int r) {
        int x = a[r], i = p-1;
        for (int j = p; j < r; j++) {
            if (a[j] <= x) trocar(a, ++i, j);
        }
        trocar(a,i+1,r);
        return i+1;
    }
    private static void insertionSort(int[] a, int p, int r) {
        // Ordena apenas o subvetor recebido, sem mexer nas outras posições.
        for (int i = p+1; i <= r; i++) {
            int chave = a[i], j = i-1;
            while (j >= p && a[j] > chave) { a[j+1] = a[j]; j--; }
            a[j+1] = chave;
        }
    }
    private static void trocar(int[] a, int i, int j) {
        int aux = a[i]; a[i] = a[j]; a[j] = aux;
    }
}
