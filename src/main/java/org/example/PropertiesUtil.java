package org.example;

import java.io.IOException;
import java.util.Properties;

public final class PropertiesUtil {
    // Читаем с файла application.properties наши данные
    private static Properties PROPERTIES = new Properties();
    static {
        loadProperties();
    }
    private PropertiesUtil() {

    }
    // Используем поиск по ключу
    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    private static void loadProperties() {
        try (var inputStream = PropertiesUtil.class.getClassLoader().getResourceAsStream("application.properties")) {
            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
