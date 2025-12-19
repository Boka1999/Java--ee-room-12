package com.digi.util;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyDataSource {
    public static final String URL = "jdbc:mysql://localhost:3306/project";
    public static final String USER = "root";
    public static final String PASSWORD = "java";
    private static Connection connection;
    public static Connection getConnection() {

        try {
            if(connection == null||connection.isClosed()) {
                Class.forName("com.mysql.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
    }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return  connection;
}

}
