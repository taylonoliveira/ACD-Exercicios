public class ShakeSort {
    public static void ordenar(int[] a) {
        int inicio = 0, fim = a.length - 1;
        boolean troca = true;
        while (troca && inicio < fim) {
            troca = false;
            // Ida: empurra o maior para o fim.
            for (int i = inicio; i < fim; i++) {
                if (a[i] > a[i+1]) { trocar(a, i, i+1); troca = true; }
            }
            fim--;
            if (!troca) break;
            troca = false;
            // Volta: traz o menor para o começo.
            for (int i = fim; i > inicio; i--) {
                if (a[i-1] > a[i]) { trocar(a, i-1, i); troca = true; }
            }
            inicio++;
        }
    }
    private static void trocar(int[] a, int i, int j) {
        int aux = a[i]; a[i] = a[j]; a[j] = aux;
    }
}
