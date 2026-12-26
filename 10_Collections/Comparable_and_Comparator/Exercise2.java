// Sort Products by Price
import java.util.*;

class Product implements Comparable<Product> {

    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {
        // TODO: Compare products by price (ascending)
        return Double.compare(this.price, other.price);
    }

    void display() {
        System.out.println(id + " | " + name + " | Rs. " + price);
    }
}

public class Exercise2 {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "Keyboard", 1500),
            new Product(102, "Mouse", 500),
            new Product(103, "Monitor", 12000),
            new Product(104, "Headphones", 2500)
        ));

        // TODO: Sort products
        Collections.sort(products);
        // TODO: Display products
        for(Product item:products){
            item.display();
        }
    }
}