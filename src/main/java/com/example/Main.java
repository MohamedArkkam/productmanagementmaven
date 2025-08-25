package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();

        // System.out.println("Adding Products:");
        // productService.addProduct(new Product("SamsungTV", "Television", "Living Room", 2022));
        // productService.addProduct(new Product("HPnotebook", "Laptop", "Table", 2024));
        // productService.addProduct(new Product("iPhone", "Smartphone", "Pocket", 2048));
        // productService.addProduct(new Product("SonyHeadphones", "Headphones", "Office", 2036));
        // productService.addProduct(new Product("DellXPS", "Laptop", "Home", 2018));
        // productService.addProduct(new Product("GoogleNest", "Smart Speaker", "Living Room", 2030));
        // productService.addProduct(new Product("BoseSoundbar", "Soundbar", "Living Room", 2022));
        // productService.addProduct(new Product("AppleWatch", "Smartwatch", "Wrist", 2060));
        // productService.addProduct(new Product("MacBookPro", "Laptop", "Office", 2015));
        // productService.addProduct(new Product("SonyCamera", "Camera", "Bag", 2036));
        // System.out.println("Products added successfully!");


        System.out.println("Product List:");
        List<Product> allProducts = productService.getAllProducts();
        for (Product product : allProducts) {
            System.out.println(product);
        }
        System.out.println("----------------------------------------------------");

        // System.out.println("getting a single product:");
        // // Product singleProduct = productService.getAllProducts().get(0);
        // // System.out.println(singleProduct);
        // Product product = productService.getProduct("iPhone");
        // System.out.println(product);
        // System.out.println("----------------------------------------------------");

        System.out.println("getting all products based on place:");
        List<Product> products = productService.getProductsByPlace("Living Room");
        for (Product product : products) {
            System.out.println(product);
        }
        System.out.println("----------------------------------------------------");


        System.out.println("Warranty expired products:");
        List<Product> products2 = productService.getProductswithExpiredWarranty();
        for (Product product : products2) {
            System.out.println(product);
        }

        System.out.println("----------------------------------------------------");

        System.out.println("getting all the values matching the word 'book':");
        List<Product> products3 = productService.getProductsByText("book");
        for (Product product : products3) {
            System.out.println(product);
        }

        System.out.println("----------------------------------------------------");
        System.out.println("getting all the values matching the word 'book':");
        List<Product> products4 = productService.getProductsByTextStream("mac");
        for (Product product : products4) {
            System.out.println(product);
        }
    }
}