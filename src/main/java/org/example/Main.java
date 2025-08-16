package org.example;

import com.mysql.cj.jdbc.Driver;

import java.sql.*;

    // Как вариант подключения (надо использовать именно через файл)
public class Main {
    public static void main(String[] args) {


        try (var con = ConnectionManager.open(); Statement stmt = con.createStatement()) {

            System.out.println("Connecting to database...");

            if (!con.isClosed()) {
                System.out.println("Successfully connected to database");
            }

            ResultSet resultSet = stmt.executeQuery("select * from curdtb");

            while (resultSet.next()) {
                System.out.println(resultSet.getInt(1));
            }

            con.close();

            if (con.isClosed()) {
                System.out.println("Connection closed");
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

    }
}