package com.example;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    List<Product> products = new ArrayList<>();
    ProductDB productDB = new ProductDB();

    public void addProduct(Product product) {
        productDB.saveProduct(product);
    }

    public List<Product> getAllProducts() {
        return productDB.fetchAllProducts();
    }

    public Product getProduct(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;

    }

    public List<Product> getProductsByPlace(String place) {
        List<Product> productsByPlace = new ArrayList<>();
        for (Product product : products) {
            if (product.getPlace().equalsIgnoreCase(place)) {
                productsByPlace.add(product);
            }
        }
        return productsByPlace;
    }

    public List<Product> getProductswithExpiredWarranty() {
        List<Product> expiredProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getWarranty() < 2026) {
                expiredProducts.add(product);
            }
        }
        return expiredProducts;
    }

    public List<Product> getProductsByText(String string) {

        List<Product> productsByText = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(string.toLowerCase()) ||
                    product.getType().toLowerCase().contains(string.toLowerCase()) ||
                    product.getPlace().toLowerCase().contains(string.toLowerCase()) ||
                    String.valueOf(product.getWarranty()).contains(string)) {
                productsByText.add(product);
            }
        }
        return productsByText;
    }

    public List<Product> getProductsByTextStream(String string) {
        return products.stream()
                .filter(product -> product.getName().toLowerCase().contains(string.toLowerCase()) ||
                        product.getType().toLowerCase().contains(string.toLowerCase()) ||
                        product.getPlace().toLowerCase().contains(string.toLowerCase()) ||
                        String.valueOf(product.getWarranty()).contains(string))
                .toList();
    }


}
