import java.util.Scanner;
class Smartphone {
    String brand;
    String model;
    int price;
    Scanner sc = new Scanner(System.in);
    void getDetails() {
        System.out.print("Enter Brand Name: ");
        brand = sc.nextLine();
        System.out.print("Enter Model Name: ");
        model = sc.nextLine();
        System.out.print("Enter Price: ");
        price = sc.nextInt();
    }
    void display() {
        System.out.println("Smartphone Details");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}
class Samsung extends Smartphone {
    void getDetails() {
        System.out.println("Samsung Smartphone");
        super.getDetails();
    }
}
class iPhone extends Smartphone {
    void getDetails() {
        System.out.println("iPhone Smartphone");
        super.getDetails();
    }
}
class Redmi extends Smartphone {
    void getDetails() {
        System.out.println("\nRedmi Smartphone");
        super.getDetails();
    }
}
class Main {
    public static void main(String[] args) {
        Smartphone obj;
        obj = new Samsung();
        obj.getDetails();
        obj.display();
        obj = new iPhone();
        obj.getDetails();
        obj.display();
        obj = new Redmi();
        obj.getDetails();
        obj.display();
    }
}
