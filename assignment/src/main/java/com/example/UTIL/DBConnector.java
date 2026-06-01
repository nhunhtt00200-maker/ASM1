package com.example.UTIL;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnector {
    static String url = "jdbc:sqlserver://localhost:1433;databaseName=ASSIGNMENT;encrypt=true;trustServerCertificate=true";
    static String username = "sa";
    static String password = "123456";

    public static Connection connection = null;
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(url, username, password);
                System.out.println("Ket noi thanh cong");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}
