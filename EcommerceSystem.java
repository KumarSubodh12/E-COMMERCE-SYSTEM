import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double calculateDiscount() {
        return 0;
    }

    double finalPrice() {
        return price - calculateDiscount();
    }
}

class Electronics extends Product {
    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    double calculateDiscount() {
        return price * 0.10;
    }
}

class Clothing extends Product {
    Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    double calculateDiscount() {
        return price * 0.20;
    }
}

class Groceries extends Product {
    Groceries(int id, String name, double price) {
        super(id, name, price);
    }

    double calculateDiscount() {
        return price * 0.05;
    }
}

public class EcommerceSystem {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Electronics(1, "Laptop", 50000));
        products.add(new Clothing(2, "Shirt", 2000));
        products.add(new Groceries(3, "Rice", 1000));

        double totalBill = 0;

        for (Product p : products) {
            System.out.println(p.name + " Final Price: " + p.finalPrice());
            totalBill += p.finalPrice();
        }

        System.out.println("Total Bill Amount: " + totalBill);
    }
}