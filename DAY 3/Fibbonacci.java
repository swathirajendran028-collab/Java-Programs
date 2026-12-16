import java.util.Scanner;
public class Fibbonacci{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int a =0;
        int b =1;
        System.out.print("enter the no of series:");
        int n = sc.nextInt();
        for(int i = 0 ;i<=n;i++){
            System.out.println(a);
            int c = a+b;
            a = b;
            b = c;
            
        }
    }
}