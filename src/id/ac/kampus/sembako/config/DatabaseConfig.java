package id.ac.kampus.sembako.config;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConfig {
    public static Connection getConnection() {
        Properties props = new Properties();
        try {
            FileInputStream file = new FileInputStream("src/id/ac/kampus/sembako/config/database.properties");
            props.load(file);
            
            return DriverManager.getConnection(
                props.getProperty("db.url"), 
                props.getProperty("db.user"), 
                props.getProperty("db.password")
            );
        } catch (Exception e) {
            System.out.println("Gagal nyambung ke database warung: " + e.getMessage());
            return null;
        }
    }
}