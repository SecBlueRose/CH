import java.util.Scanner;
public class Partitions {
    static long calls = 0;
    static long count = 0;
    static final int MAX_N = 60;
    static void partition(int remaining, int maxPart, String prefix) {
        calls++;
        if (remaining == 0) {
            System.out.println(prefix.trim());
            count++;
            return;
        }
        if (maxPart == 0) {
            return;
        }
        if (maxPart > remaining) {
            partition(remaining, remaining, prefix);
            return;
        }
        partition(remaining - maxPart, maxPart, prefix + " " + maxPart); // use maxPart
        partition(remaining, maxPart - 1, prefix);                       // or use smaller parts
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 1 || n > MAX_N) {
            System.out.println("Wrong input: n must be between 1 and " + MAX_N);
            return;
        }
        partition(n, n, "");
        System.out.println(count + " partitions");
        System.out.println("calls: " + calls);
    }
}
