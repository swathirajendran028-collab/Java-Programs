import java.util.Scanner;
public class Loop{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no :");
        int a = sc.nextInt();
        for (int i = 1;i <= a;i++){
            for(int j = 1; j<=a;j++){
                System.out.print("&");   
            }
              System.out.println(" ");
            
            
        }
        
}
}