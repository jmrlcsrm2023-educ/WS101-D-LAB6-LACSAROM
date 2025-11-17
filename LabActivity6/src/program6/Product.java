package program6;

import java.util.ArrayList;
import java.util.Scanner;

// #6 Setup: Create an ArrayList of Product objects, where
// Product has fields like name (String) and price (double).

public class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return "Product name: " + name + ", Product price: " + price;
    }
}

