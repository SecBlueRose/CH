import java.util.Scanner;
public class PowerMod {
    static long slowCalls = 0;
    static long fastCalls = 0;


    static long powSlow(long a, long n, long m) {
        slowCalls++;
        if (n == 0) {
            return 1 % m;
        }
        return (a * powSlow(a, n - 1, m)) % m;
    }


    static long powFast(long a, long n, long m) {
        fastCalls++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powFast(a, n / 2, m);
        long result = (half * half) % m;
        if (n % 2 == 1) {
            result = (result * a) % m;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();
        if (n < 0 || m < 1 || m > Integer.MAX_VALUE) {
            System.out.println("Wrong input: need n >= 0 and 1 <= m <= " + Integer.MAX_VALUE);
            return;
        }
        a = ((a % m) + m) % m;

        System.out.println("fast: " + powFast(a, n, m) + " (calls: " + fastCalls + ")");
        try {
            System.out.println("slow: " + powSlow(a, n, m) + " (calls: " + slowCalls + ")");
        } catch (StackOverflowError e) {
            System.out.println("slow: StackOverflowError after " + slowCalls
                    + " calls - the recursion is too deep for the call stack");
        }
    }
}
