package com.traffic.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
   // private static final String URL = "jdbc:mysql://localhost:3306/traffic_system";
	private static final String URL = "jdbc:mysql://localhost:3306/traffic_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

   private static final String USER = System.getenv("DB_USER");
private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() {
        Connection conn = null;
        try {
         
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database connected successfully!");
        } catch (Exception e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
        }
        return conn;
    }

    public static void main(String[] args) {
        getConnection();
    }
}

