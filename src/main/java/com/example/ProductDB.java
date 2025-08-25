package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class ProductDB {

    Connection connection = null;

    public ProductDB() {
        String url = "jdbc:postgresql://localhost:5432/product";
        String user = "project02";
        String password = "project02";
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveProduct(Product product) {
        String insertSQL = "INSERT INTO productM (name, type, place, warranty) VALUES (?, ?, ?, ?)";
        try (var preparedStatement = connection.prepareStatement(insertSQL)) {
            preparedStatement.setString(1, product.getName());
            preparedStatement.setString(2, product.getType());
            preparedStatement.setString(3, product.getPlace());
            preparedStatement.setInt(4, product.getWarranty());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Product> fetchAllProducts() {
        String selectSQL = "SELECT * FROM productM";
        List<Product> products = new java.util.ArrayList<>();
        try (var statement = connection.createStatement();
             var resultSet = statement.executeQuery(selectSQL)) {
            while (resultSet.next()) {
                Product product = new Product();
                product.setName(resultSet.getString("name"));
                product.setType(resultSet.getString("type"));
                product.setPlace(resultSet.getString("place"));
                product.setWarranty(resultSet.getInt("warranty"));
                products.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

}
