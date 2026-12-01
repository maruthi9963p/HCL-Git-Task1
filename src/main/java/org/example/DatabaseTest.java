package org.example;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseTest {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String username = "root";
        String password = "Maruthi@1234";

        try {

            // Step 1: Establish connection
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database Connected Successfully!");

            // Step 2: Create statement
            Statement stmt = con.createStatement();

            // Step 3: Execute SQL query
            ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM students");

            // Step 4: Display records
            System.out.println("\nStudent Details");

            while (rs.next()) {

                System.out.println("ID: " +
                        rs.getInt("id"));

                System.out.println("Name: " +
                        rs.getString("name"));

                System.out.println("Branch: " +
                        rs.getString("branch"));

                System.out.println("Marks: " +
                        rs.getInt("marks"));

                System.out.println("-------------------");
            }

            // Step 5: Close connection
            rs.close();
            stmt.close();
            con.close();

            System.out.println("Database Connection Closed");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}

