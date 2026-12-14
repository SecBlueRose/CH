import java.util.Scanner;

public class FibonacciLike {
    static long calls = 0;
    static final int MAX_N = 45;

    static long g(int n, long p, long q) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return g(n - 1, p, q) + g(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Wrong input: n must be >= 0");
            return;
        }
        if (n > MAX_N) {
            System.out.println("n is too big: without stored results it needs ~2^n calls (max " + MAX_N + ")");
            return;
        }
        long result = g(n, p, q);
        System.out.println(result + " (calls: " + calls + ")");
    }
}
