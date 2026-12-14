import java.util.Scanner;

public class Hanoi {
    static long calls = 0;
    static long moves = 0;
    static final int MAX_N = 20;

    static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        hanoi(n - 1, via, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0 || n > MAX_N) {
            System.out.println("Wrong input: n must be between 0 and " + MAX_N);
            return;
        }
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);
    }
}
