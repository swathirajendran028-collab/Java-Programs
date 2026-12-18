import java.util.Scanner;
public class CheckChar {
    public static void main(String[] args) {
        String s;
        char ch;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        s = sc.nextLine();
        System.out.println("Enter a character:");
        ch = sc.next().charAt(0);
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ch) {
                found = true;
                break;
            }
        }
        