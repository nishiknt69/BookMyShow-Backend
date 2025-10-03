package config;

import java.sql.*;

public class DataBaseConfig {
    static String url = "jdbc:mysql://localhost:3306/bookmymovies";
    static String username = "root";
    static String password = "Manju@11513";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,username,password);
    }

}
