package com.example.config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties props = new Properties();
    static {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            props.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }
    public static String get(String key) { return System.getProperty(key, props.getProperty(key)); }
    public static int getInt(String key, int def) {
        try { return Integer.parseInt(get(key)); } catch (Exception ex) { return def; }
    }
    public static boolean getBool(String key, boolean def) {
        try { return Boolean.parseBoolean(get(key)); } catch (Exception ex) { return def; }
    }
}
