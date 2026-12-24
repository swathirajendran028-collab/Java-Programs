import java.util.Scanner;
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {
        return a + b;
    }
    int sub(int a, int b) {
        return a - b;
    }
    double sub(double a, double b) {
        return a - b;
    }
    int mul(int a, int b) {
        return a * b;
    }
    double mul(double a, double b) {
        return a * b;
    }
    int div(int a, int b) {
        return a / b;
    }
    double div(double a, double b) {
        return a / b;
    }
    int mod(int a, int b) {
        return a % b;
    }
    double mod(double a, double b) {
        return a % b;
    }
}
class Mathoperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator obj = new Calculator();
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();
        System.out.println("\nInteger Operations");
        System.out.println("Addition: " + obj.add(a, b));
        System.out.println("Subtraction: " + obj.sub(a, b));
        System.out.println("Multiplication: " + obj.mul(a, b));
        System.out.println("Division: " + obj.div(a, b));
        System.out.println("Modulus: " + obj.mod(a, b));
        System.out.print("\nEnter First Decimal Number: ");
        double x = sc.nextDouble();
        System.out.print("Enter Second Decimal Number: ");
        double y = sc.nextDouble();
        System.out.println("\nDouble Operations");
        System.out.println("Addition: " + obj.add(x, y));
        System.out.println("Subtraction: " + obj.sub(x, y));
        System.out.println("Multiplication: " + obj.mul(x, y));
        System.out.println("Division: " + obj.div(x, y));
        System.out.println("Modulus: " + obj.mod(x, y));
    }
}
