package org.SeleniumAutomation.UI.configs;

import org.SeleniumAutomation.UI.utils.LogUtils;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    /**
     * method to load the properties
     */
    public static void loadProperties() {
        if (properties == null) {
            properties = new Properties();
            try (FileInputStream inputStream = new FileInputStream(CONFIG_FILE_PATH)) {
                properties.load(inputStream);
                LogUtils.info(ConfigReader.class,"Successfully loaded properties from " + CONFIG_FILE_PATH);
            } catch (IOException e) {
                LogUtils.error(ConfigReader.class,"Failed to load properties from " + CONFIG_FILE_PATH, e);
            }
        }
    }

    /**
     * get a specific property
     * @param key - input key from config.properties
     * @return - returns the corresponding value of that key
     */
    public static String getProperty(String key) {
        if (properties == null) {
            loadProperties();
        }
        String value = properties.getProperty(key);
        if (value == null) {
            LogUtils.warn(ConfigReader.class,"Property " + key + " not found in " + CONFIG_FILE_PATH);
        }
        return value;
    }
}
