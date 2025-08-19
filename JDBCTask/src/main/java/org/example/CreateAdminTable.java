package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
;

public class CreateAdminTable {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/Admin_database";
        String user = "root";
        String password = "12345";


        String createTableSQL = "CREATE TABLE  admin (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(50) NOT NULL, " +
                "email VARCHAR(100) NOT NULL UNIQUE, " +
                "password VARCHAR(50) NOT NULL" +
                ")";

        try (
                Connection connection = DriverManager.getConnection(url, user, password);

                Statement statement = connection.createStatement())
        {

            statement.executeUpdate(createTableSQL);
            System.out.println("Admin table created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



