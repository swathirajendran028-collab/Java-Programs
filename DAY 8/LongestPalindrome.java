import java.util.Scanner;
public class LongestPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String longest = "";
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                String temp = str.substring(i, j);
                String rev = "";
                for (int k = temp.length() - 1; k >= 0; k--) {
                    rev = rev + temp.charAt(k);
                }
                if (temp.equals(rev) && temp.length() > longest.length()) {
                    longest = temp;
                }
            }
        }
        System.out.println("Longest Palindrome: " + longest);
        sc.close();
    }
}
