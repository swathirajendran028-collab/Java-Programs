import java.util.Scanner;
public class Lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no 1: ");
        int a = sc.nextInt();
        System.out.print("Enter no 2: ");
        int b = sc.nextInt();
        int c = 1;
        int max = Math.max(a,b);
        for(int i = 2 ;i <=max;i++){
            if(a % i == 0 && b % i == 0){
                c = c*i;
            }
        }
        System.out.print(c);
        
    }
}