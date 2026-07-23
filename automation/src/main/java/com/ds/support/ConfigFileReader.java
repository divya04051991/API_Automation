package com.ds.support;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigFileReader {

    private static Properties properties = new Properties();

    static {
        try (InputStream input = ConfigFileReader.class.getClassLoader()
                .getResourceAsStream("testdata/Config.properties")) {
            if (input == null) {
                throw new RuntimeException("Config.properties file not found in classpath at testdata/Config.properties");
            }
            properties.load(input);
            System.out.println("Config loaded: " + properties);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Config.properties", e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException(key + " - property is not found!");
        }
        return value;
    }

    public static void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }
}
