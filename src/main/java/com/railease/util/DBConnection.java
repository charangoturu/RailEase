package com.railease.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/railease";
    private static final String USER = "root";
    private static final String PASSWORD = "charan@22";

    private static Connection connection;

    private DBConnection() {
        // private constructor to prevent instantiation
    }

    public static Connection getConnection(){
        try{
            if(connection == null || connection.isClosed()) {
                Properties props = new Properties();
                props.setProperty("user", USER);
                props.setProperty("password", PASSWORD);
                props.setProperty("useSSL", "false");
                props.setProperty("autoReconnect", "true");

                connection = DriverManager.getConnection(URL, props);
                System.out.println("[DBConnection] Connected to MySQL successfully.");
            }
        }catch(SQLException e){
            System.err.println("[DBConnection] Connection failed: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DBConnection] Connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DBConnection] Failed to close connection: " + e.getMessage());
        }
    }

}
