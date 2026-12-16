import java.util.Scanner;
public class Gcd{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no 1: ");
        int a = sc.nextInt();
        System.out.print("Enter no 2: ");
        int b = sc.nextInt();
        int c = 0;
        int min = Math.min(a,b);
        for(int i = 1; i<=min;i++){
            if(a % i == 0 && b % i == 0){
                c = i;
            }
        }
        System.out.print(c);
        
    }
}