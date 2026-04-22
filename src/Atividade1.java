public class Atividade1 {

    public static long fatorial(int n) {
        // Validação básica
        if (n < 0) {
            throw new IllegalArgumentException("Número deve ser não negativo");
        }

        // Condição de parada
        if (n == 0 || n == 1) {
            return 1;
        }

        // Chamada recursiva
        return n * fatorial(n - 1);
    }

    public static void main(String[] args) {
        int numero1 = 3;
        int numero2 = 7;

        System.out.println("Fatorial de " + numero1 + ": " + fatorial(numero1)); // 6
        System.out.println("Fatorial de " + numero2 + ": " + fatorial(numero2)); // 5040
    }
}
