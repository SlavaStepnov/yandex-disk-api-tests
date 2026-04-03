package config;

import java.util.Properties;

public class ConfigProvider {

    private static ConfigProvider instance;
    private static final String CONFIG_FILE = "src/main/resources/config.properties";
    private final Properties properties;

    private ConfigProvider() {
        this.properties = PropertyReader.loadProperties(CONFIG_FILE);
    }

    public static ConfigProvider getInstance() {
        if (instance == null) {
            instance = new ConfigProvider();
        }
        return instance;
    }

    public String getBaseUri() {
        return properties.getProperty("baseUri");
    }

    public String getToken() {
        return properties.getProperty("token");
    }
}
