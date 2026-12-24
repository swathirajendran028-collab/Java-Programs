import java.util.Scanner;
abstract class Bank {
    abstract void getDetails();
}
class Account extends Bank {
    String name;
    long accno;
    int balance = 10000;
    Scanner sc = new Scanner(System.in);
    void getDetails() {
        System.out.print("Enter Account Holder Name: ");
        name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        accno = sc.nextLong();
    }
    void deposit() {
        System.out.print("Enter Deposit Amount: ");
        int amount = sc.nextInt();
        balance = balance + amount;
        System.out.println("Amount Deposited Successfully");
    }
    void withdraw() {
        System.out.print("Enter Withdraw Amount: ");
        int amount = sc.nextInt();
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn Successfully");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    void display() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accno);
        System.out.println("Balance: " + balance);
    }
}
class Bankdetails {
    public static void main(String[] args) {
        Account obj = new Account();
        obj.getDetails();
        obj.deposit();
        obj.withdraw();
        obj.display();
    }
}
