package org.example;

public class Product {
    public String name;
    public int price;

    //getters
    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
    //setters
    public void setPrice(int price) {
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }
    //constructor
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
    //toString
    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
