package it.turing.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConfig {

    private static final String CONFIG_FILE =
            "database_credentials.properties";

    private final String url;
    private final String username;
    private final String password;

    public  DatabaseConfig() {
        Properties properties = loadProperties();

        String host = getProps(properties, "db.host");
        String port = getProps(properties, "db.port");
        String database = getProps(properties, "db.name");

        this.username = getProps(properties, "db.username");
        this.password = getProps(properties, "db.password");

        this.url = String.format(
                "jdbc:mysql://%s:%s/%s?serverTimezone=Europe/Rome",
                host,
                port,
                database
        );
    }


    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    private Properties loadProperties() {

        Properties props = new Properties();

        Path configPath = Path.of(CONFIG_FILE);

        if(Files.notExists(configPath)) {
            throw new IllegalStateException(
                    "Configuration file not found:  " + CONFIG_FILE
            );
        }

        try(InputStream input = Files.newInputStream(configPath)){
            props.load(input);
        }
        catch (IOException e) {
            throw new RuntimeException(
                    "Unable to read DB configuration file:  " + CONFIG_FILE, e);
        }

        return props;
    }

    private String getProps(
            Properties props,
            String key
    ){
        String value = props.getProperty(key);

        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing value for key: " + key);
        }

        return value;
    }
}
