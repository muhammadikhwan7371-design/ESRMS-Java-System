/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esrms.database;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    public static void main(String[] args) {

        getConnection();

    }

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/esrms",
                    "root",
                    ""
            );

            System.out.println("Database Connected!");

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Database Connection Failed: " + e.getMessage()
            );

        }

        return con;

    }

}