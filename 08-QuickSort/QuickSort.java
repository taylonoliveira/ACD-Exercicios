public class QuickSort {
    public static void ordenar(int[] a) { quickSort(a, 0, a.length-1); }
    private static void quickSort(int[] a, int p, int r) {
        if (p < r) {
            int q = particiona(a, p, r);
            quickSort(a, p, q-1);
            quickSort(a, q+1, r);
        }
    }
    private static int particiona(int[] a, int p, int r) {
        int m = p + (r-p)/2;
        // Ordena só os três candidatos, deixando a mediana no meio.
        if (a[p] > a[m]) trocar(a,p,m);
        if (a[m] > a[r]) trocar(a,m,r);
        if (a[p] > a[m]) trocar(a,p,m);
        trocar(a,m,r); // O resto da partição continua igual ao QuickSort da aula.
        int x = a[r], i = p-1;
        for (int j = p; j < r; j++) {
            if (a[j] <= x) trocar(a, ++i, j);
        }
        trocar(a,i+1,r);
        return i+1;
    }
    private static void trocar(int[] a, int i, int j) {
        int aux = a[i]; a[i] = a[j]; a[j] = aux;
    }
}
