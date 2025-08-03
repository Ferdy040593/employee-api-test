package com.api.testing.tests;

import com.api.testing.config.ApiConfig;
import io.restassured.RestAssured;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeSuite
    public void setupSuite() {
        logger.info("Setting up test suite");

        // Set RestAssured base URI from config
        RestAssured.baseURI = ApiConfig.getBaseUrl();

        // Set default request/response logging
        if (Boolean.parseBoolean(ApiConfig.getProperty("api.log.request-response", "true"))) {
            RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        }
    }

    @BeforeClass
    public void setupClass() {
        logger.info("Setting up test class: {}", this.getClass().getSimpleName());
    }

    @BeforeMethod
    public void setupMethod() {
        logger.info("Starting test method");
    }
}