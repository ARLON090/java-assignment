package week4;
import java.util.Scanner;

class Product {
    String name;
    double price;

    Product(String n, double p) {
        name = n;
        price = p;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}

class Electronics extends Product {
    int warranty;
    Electronics(String n, double p, int w) {
        super(n, p);
        warranty = w;
    }

    void display() {
        System.out.println("Electronics");
        super.display();
        System.out.println("Warranty: " + warranty);
    }
}

class Clothing extends Product {
    String size;

    Clothing(String n, double p, String s) {
        super(n, p);
        size = s;
    }

    void display() {
        System.out.println("Clothing");
        super.display();
        System.out.println("Size: " + size);
    }
}

class Grocery extends Product {
    String expiry;

    Grocery(String n, double p, String e) {
        super(n, p);
        expiry = e;
    }

    void display() {
        System.out.println("Grocery");
        super.display();
        System.out.println("Expiry: " + expiry);
    }
}

public class ProductCatalog {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Electronics 2.Clothing 3.Grocery");
        int ch = sc.nextInt();
        sc.nextLine();

        if (ch == 1) {
            Electronics e = new Electronics("Phone", 50000, 2);
            e.display();
        }
        else if (ch == 2) {
            Clothing c = new Clothing("T-Shirt", 1000, "M");
            c.display();
        }
        else if (ch == 3) {
            Grocery g = new Grocery("Milk", 100, "2 days");
            g.display();
        }

        sc.close();
    }
}