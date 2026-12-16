import java.util.Scanner;
public class Checkpalindrome {
    public static void main(String[]args){
        int num,reverse=0,temp;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        num = sc.nextInt();
        temp = num;
        while(temp>0){
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp/10;
        }
        if(num == reverse){
            System.out.print(num+" is a Palindrome Number");
        }
        else{
            System.out.print(num+" is not a Palindrome Number");
        }
        sc.close();
        }
}