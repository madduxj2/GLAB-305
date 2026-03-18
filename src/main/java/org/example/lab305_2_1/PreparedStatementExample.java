package org.example.lab305_2_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatementExample {
    public static void main(String[] args) {

        String dburl = "jdbc:mysql://localhost:3306/classicmodels";
        String user = "root";
        String password = "password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(dburl, user, password);
            System.out.println("Connected!");

            String updateSQL = "UPDATE employees SET firstName=?, lastName=? WHERE employeeNumber=?";
            PreparedStatement ps = con.prepareStatement(updateSQL);

            ps.setString(1, "UpdatedFirst");
            ps.setString(2, "UpdatedLast");
            ps.setInt(3, 9999);

            ps.executeUpdate();
            System.out.println("Updated!");

            String selectSQL = "SELECT * FROM employees WHERE employeeNumber = ?";
            ps = con.prepareStatement(selectSQL);
            ps.setInt(1, 9999);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("First Name: " + rs.getString("firstName"));
                System.out.println("Last Name: " + rs.getString("lastName"));
                System.out.println("Email: " + rs.getString("email"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}