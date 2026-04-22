import java.util.HashMap;
import java.util.Map;

public class Atividade2 {

    // 🔹 Memoization (Top-Down)
    private static Map<Integer, Long> memo = new HashMap<>();

    public static long fatorialTopDown(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Número deve ser não negativo");
        }

        if (n == 0 || n == 1) {
            return 1;
        }

        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        long resultado = n * fatorialTopDown(n - 1);
        memo.put(n, resultado);

        return resultado;
    }

    // 🔹 Bottom-Up (iterativo)
    public static long fatorialBottomUp(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Número deve ser não negativo");
        }

        long resultado = 1;

        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }

    public static void main(String[] args) {
        int numero = 7;

        System.out.println("Top-Down: " + fatorialTopDown(numero));
        System.out.println("Bottom-Up: " + fatorialBottomUp(numero));
    }
}
