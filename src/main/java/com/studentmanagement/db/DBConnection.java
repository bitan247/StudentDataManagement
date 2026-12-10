package com.studentmanagement.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=StudentDataManagement;encrypt=true;trustServerCertificate=true";

    private static final String USER = "betelhem";
    private static final String PASSWORD = "@bit123";

    public static Connection getConnection() {

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection connection = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database connected successfully");

            return connection;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}