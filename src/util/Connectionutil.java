package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connectionutil {


    public static Connection getconnection() {

        String url = "jdbc:mysql://localhost:3306/isj016";
        String username = "root";
        String password = "root";

        Connection connection=null;

        try {
                connection = DriverManager.getConnection(url, username, password);

        } catch (SQLException e) {
            System.out.println("Unable to get connection: " + e.getMessage());
        }

        return connection;
    }
}