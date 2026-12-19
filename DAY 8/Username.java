import java.util.Scanner;
public class Username{ 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        String username = name.toLowerCase().replace(" ", "") + num;
        System.out.println("Generated Username: " + username);
        sc.close();
    }
}
