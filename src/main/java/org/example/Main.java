package org.example;
import java.sql.*;

// Как вариант подключения (надо использовать именно через файл)
// Простой вариант
public class Main {
    public static void main(String[] args) {

        // Закрываем в помощью трай с ресурсами
        try (var con = ConnectionManager.open(); Statement stmt = con.createStatement()) {

            System.out.println("Connecting to database...");

            if (!con.isClosed()) {
                System.out.println("Successfully connected to database");
            }
            // Добавляем в резаулсет
            ResultSet resultSet = stmt.executeQuery("select * from curdtb");
            // Читаем с него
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