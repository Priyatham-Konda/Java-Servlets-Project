package com.dataskate.config;

import jakarta.servlet.ServletContextListener;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.annotation.WebListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebListener
public class DatabaseInitializationListener implements ServletContextListener {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializationListener.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            logger.info("Initializing database connection...");
            DatabaseConfig.getDataSource();
            logger.info("Database connection initialized successfully.");
        } catch (Exception e) {
            logger.error("Failed to initialize database connection", e);
            throw new RuntimeException("Application failed to start: Database initialization error", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            logger.info("Closing database connections...");
            DatabaseConfig.closeDataSource();
            logger.info("Database connections closed successfully.");
        } catch (Exception e) {
            logger.error("Error while closing database connections", e);
        }
    }
}
