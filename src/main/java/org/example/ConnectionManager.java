package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
// Файнал класс потому что является Util классом
public  final class ConnectionManager {

    private static final String PASSWORD_KEY = "db.password";
    private static final String USERNAME_KEY = "db.username";
    private static final String HOST_KEY = "db.url";

    private ConnectionManager() {

    }
    // Открываем подключение
    public static Connection open()  {
        try {
            return DriverManager.getConnection(PropertiesUtil.get(HOST_KEY), PropertiesUtil.get(USERNAME_KEY), PropertiesUtil.get(PASSWORD_KEY));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
