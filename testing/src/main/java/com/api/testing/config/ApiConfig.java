package com.api.testing.config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ApiConfig {
    private static final Logger logger = LogManager.getLogger(ApiConfig.class);
    private static Properties properties;
    @Getter
    private static RequestSpecification requestSpec;

    static {
        try {
            properties = loadProperties();
            setupRequestSpecification();
        } catch (IOException e) {
            logger.error("Failed to load properties file", e);
        }
    }

    private static Properties loadProperties() throws IOException {
        properties = new Properties();
        String configPath = System.getProperty("config.path", "src/main/resources/config.properties");
        FileInputStream fis = new FileInputStream(configPath);
        properties.load(fis);
        fis.close();
        return properties;
    }

    private static void setupRequestSpecification() {
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(getBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer a51279cccc22775a5893428ca91f15975d4828ec5a984b69a5f4d1bd2aeac586")
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }

    public static String getBaseUrl() {
        return getProperty("api.base.url");
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}