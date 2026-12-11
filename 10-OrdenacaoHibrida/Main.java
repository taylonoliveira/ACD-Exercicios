import java.util.Arrays;
import java.util.Random;
public class Main {
    private static void testar(int[] vetor) {
        int[] esperado = vetor.clone();
        Arrays.sort(esperado); // Só para conferir o resultado, não faz parte do algoritmo.
        OrdenacaoHibrida.ordenar(vetor);
        if (!Arrays.equals(vetor, esperado)) throw new AssertionError("Falhou: " + Arrays.toString(vetor));
    }
    public static void main(String[] args) {
        int[] exemplo = {5, -2, 9, 1, 5, 0};
        System.out.println("Antes: " + Arrays.toString(exemplo));
        testar(exemplo);
        System.out.println("Depois: " + Arrays.toString(exemplo));
        testar(new int[] {}); testar(new int[] {1});
        testar(new int[] {1,2,3,4}); testar(new int[] {4,3,2,1});
        testar(new int[] {3,3,3,3});
        testar(new int[] {Integer.MAX_VALUE,0,Integer.MIN_VALUE,-1});
        Random rand = new Random(42);
        for (int n : new int[] {15,16,17,32,100,1000}) {
            int[] a = new int[n], crescente = new int[n], decrescente = new int[n];
            for (int i = 0; i < n; i++) { a[i] = rand.nextInt(201)-100; crescente[i] = i; decrescente[i] = n-i; }
            testar(a); testar(crescente); testar(decrescente); testar(new int[n]);
        }
        System.out.println("31 casos de teste OK");
    }
}
