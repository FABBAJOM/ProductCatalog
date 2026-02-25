package org.example;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main() {
        Product p1 = new Product("Milk", 2);
        Product p2 = new Product("Eggs", 30);
        Product p3 = new Product("Soy", 4);
        Product p4 = new Product("Oats", 3);
        Product p5 = new Product("Screwdriver", 16);
        Product p6 = new Product("Calculator", 100);
        Product p7 = new Product("Pencils", 5);
        Product p8 = new Product("Almonds", 1);
        Product p9 = new Product("Notebook", 6);
        Product p10 = new Product("Tissues", 59);

        ArrayList<Product> catalog = new ArrayList<>();
        catalog.add(p1);
        catalog.add(p2);
        catalog.add(p3);
        catalog.add(p4);
        catalog.add(p5);
        catalog.add(p6);
        catalog.add(p7);
        catalog.add(p8);
        catalog.add(p9);
        catalog.add(p10);
        
        //input for the item
        Scanner sc = new Scanner(System.in);
        System.out.println("What are you looking for: ");
        String searchName = sc.nextLine();
        
        //search of the item
        selectionSort(catalog);
        boolean condition=false;
        for (int i=0; i<catalog.size(); i++){
            if (Objects.equals(catalog.get(i).getName(), searchName)){
                condition=true;
                System.out.println("Here's what we found: " + catalog.get(i).getName());
                break;
            }
        }
        if (!condition){
            System.out.println("Product not found");
        }

        //total price output
        int sum = totalPrice(catalog, 0);
        System.out.println("The total price of all products in the catalog: " + sum);

    }

    public static void selectionSort(ArrayList<Product> catalog) {
        for (int i = 0; i < catalog.size(); i++) {
            int min = i;
            for (int j = i; j < catalog.size(); j++) {
                if (catalog.get(j).getPrice() < catalog.get(min).getPrice()) {
                    min = j;
                }
            }
            Product temp = catalog.get(i);
            catalog.set(i, catalog.get(min));
            catalog.set(min, temp);
        }
    }

    public static int totalPrice(ArrayList<Product> catalog, int sum){
        for (Product product : catalog) {
             sum = sum + product.getPrice();
        }
        return sum;
    }
}
