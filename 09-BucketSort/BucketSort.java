import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;
public class BucketSort {
    public static void ordenar(int[] a) {
        int n = a.length;
        if (n < 2) return;
        int min = a[0], max = a[0];
        for (int x : a) { if (x < min) min = x; if (x > max) max = x; }
        if (min == max) return;
        ArrayList<LinkedList<Integer>> baldes = new ArrayList<>();
        for (int i = 0; i < n; i++) baldes.add(new LinkedList<>());
        // Normaliza os inteiros, inclusive negativos. Usa long para evitar overflow.
        long faixa = (long) max - min + 1;
        for (int x : a) {
            int indice = (int) (((long) x - min) * n / faixa);
            baldes.get(indice).add(x);
        }
        int pos = 0;
        for (LinkedList<Integer> balde : baldes) {
            insertionSort(balde);
            for (int x : balde) a[pos++] = x;
        }
    }
    private static void insertionSort(LinkedList<Integer> lista) {
        // Tira um valor de cada vez e insere na posição certa de outra lista.
        LinkedList<Integer> ordenada = new LinkedList<>();
        for (int x : lista) {
            ListIterator<Integer> it = ordenada.listIterator();
            while (it.hasNext()) {
                if (it.next() > x) { it.previous(); break; }
            }
            it.add(x);
        }
        lista.clear(); lista.addAll(ordenada);
    }
}
