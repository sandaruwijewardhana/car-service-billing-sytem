package Forms;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static String serverIP;
    private static String serverPort;
    private static String databaseName;
    private static String username;
    private static String password;

    // Method to load configuration from the external config.properties file
    public static void loadConfig() {
        Properties prop = new Properties();
        try (FileInputStream input = new FileInputStream("config.properties")) {  // Look for an external config file
            prop.load(input);
            serverIP = prop.getProperty("server.ip");
            serverPort = prop.getProperty("server.port");
            databaseName = prop.getProperty("database.name");
            username = prop.getProperty("username");
            password = prop.getProperty("password");

        } catch (IOException e) {
            System.out.println("Config file not found or unable to load config.properties");
            e.printStackTrace();
        }
    }

    // Method to establish a connection to the database
    public static Connection connectDB() {
        loadConfig();  // Load config before connecting
        Connection conn = null;
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Construct the database URL with the loaded config properties
            String url = "jdbc:mysql://" + serverIP + ":" + serverPort + "/" + databaseName;

            // Connect to the database
            conn = DriverManager.getConnection(url, username, password);

            System.out.println("Connection established successfully!");

        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("There were errors while connecting to DB");
            e.printStackTrace();
        }
        return conn;
    }
}
