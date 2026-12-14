import java.util.Scanner;
public class BaseDigitSum {
    static int calls = 0;
    static int DigitSum(int n, int b){
        calls++;
        System.out.println("calls:" + calls);
        if (n == 0){
            return 0;
        }
        int lastDigit = n%b;
        int rest = n/b;
        return lastDigit + DigitSum(rest, b);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        if (b<2 || n<0){
            System.out.println("Wrong input");
                    return ;
        }
        System.out.println(DigitSum(n, b));

    }
    }