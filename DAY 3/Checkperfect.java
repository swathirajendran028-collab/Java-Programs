
import java.util.Scanner;
public class Checkperfect {
    public static void main(String[] args) {
        int num, sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        num = sc.nextInt();
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }

        if (num == sum) {
            System.out.print(num + " is a Perfect Number");
        } else {
            System.out.print(num + " is not a Perfect Number");
        }

        sc.close();
    }
}
