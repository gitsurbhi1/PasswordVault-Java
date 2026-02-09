package com.passwordvault.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection(){
        final String url = "jdbc:mysql://localhost:3306/password_vault_db";
        final String username = "YOUR_DB_USERNAME";
        final String password = "YOUR_DB_PASSWORD";
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
