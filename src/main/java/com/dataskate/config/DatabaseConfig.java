package com.dataskate.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.sql.DataSource;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConfig {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);
    private static HikariDataSource dataSource;
    private static final String PROPERTIES_FILE = "settings.properties";

    static {
        // Add shutdown hook to clean up resources
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            closeDataSource();
        }));
    }

    public static DataSource getDataSource() {
        if (dataSource == null) {
            synchronized (DatabaseConfig.class) {
                if (dataSource == null) {
                    initializeDataSource();
                }
            }
        }
        return dataSource;
    }    private static void initializeDataSource() {
        try {
            // Explicitly load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");
            
            Properties props = loadProperties();
            HikariConfig config = createHikariConfig(props);
            
            // Set driver class name explicitly
            config.setDriverClassName("org.postgresql.Driver");
            
            dataSource = new HikariDataSource(config);
            logger.info("Database connection pool initialized successfully");
        } catch (IOException e) {
            logger.error("Failed to load database properties from {}", PROPERTIES_FILE, e);
            throw new RuntimeException("Failed to load database properties", e);
        } catch (Exception e) {
            logger.error("Failed to initialize database connection pool", e);
            throw new RuntimeException("Failed to initialize database connection pool", e);
        }
    }

    private static Properties loadProperties() throws IOException {
        Properties props = new Properties();
        try (var inputStream = DatabaseConfig.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (inputStream == null) {
                throw new IOException("Could not find " + PROPERTIES_FILE);
            }
            props.load(inputStream);
            logger.debug("Loaded database properties from {}", PROPERTIES_FILE);
        }
        return props;
    }

    private static HikariConfig createHikariConfig(Properties props) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(props.getProperty("db.url"));
        config.setUsername(props.getProperty("db.username"));
        config.setPassword(props.getProperty("db.password"));
        
        // Connection pool settings
        config.setConnectionTimeout(getLongProperty(props, "db.connectionTimeout", 5000));
        config.setMaxLifetime(getLongProperty(props, "db.maxLifetime", 1800000));
        config.setIdleTimeout(getLongProperty(props, "db.idleTimeout", 600000));
        config.setMinimumIdle(getIntProperty(props, "db.minimumIdle", 1));
        config.setMaximumPoolSize(getIntProperty(props, "db.maximumPoolSize", 5));
        
        return config;
    }

    private static long getLongProperty(Properties props, String key, long defaultValue) {
        try {
            return Long.parseLong(props.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.warn("Invalid value for {}, using default: {}", key, defaultValue);
            return defaultValue;
        }
    }

    private static int getIntProperty(Properties props, String key, int defaultValue) {
        try {
            return Integer.parseInt(props.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.warn("Invalid value for {}, using default: {}", key, defaultValue);
            return defaultValue;
        }
    }

    public static void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            try {
                dataSource.close();
                logger.info("Database connection pool closed successfully");
            } catch (Exception e) {
                logger.error("Error closing database connection pool", e);
            }
        }
    }
}