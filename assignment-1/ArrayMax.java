import java.util.Scanner;
public class ArrayMax {
    static int calls = 0;
    static int findMax(int[] arr, int i) {
        calls++;
        if (i == arr.length - 1){
        return arr[i];
        }
        int restMax = findMax(arr, i+1);
        return Math.max(arr[i],restMax);
    }

    static int readCalls = 0;

    static void readArray(Scanner sc, int[] arr, int i) {
        readCalls++;
        if (i == arr.length) {
            return;
        }
        arr[i] = sc.nextInt();
        readArray(sc, arr, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Wrong input: the array must have at least 1 element");
            return;
        }
        int[] arr = new int[n];
        readArray(sc, arr, 0);
        System.out.println(findMax(arr, 0));
        System.out.println("calls: " + calls + " (readArray calls: " + readCalls + ")");
    }
}
x