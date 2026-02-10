package com.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "1234";


        try {
            // Establishing connection
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement statement = conn.createStatement();

            System.out.println("connection successful!");

            // Your JDBC code here

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}