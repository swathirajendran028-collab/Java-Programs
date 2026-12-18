import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        String str, revString= "";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String s = sc.nextLine().toLowerCase();
        for(int i = s.length() - 1; i >= 0; i--) {
            revString = revString + s.charAt (i);
        }
        if(s.equals(revString)){
            System.out.println("Palindrome");
        }else{
             System.out.println(" Not Palindrome");
        }
    }
}


        