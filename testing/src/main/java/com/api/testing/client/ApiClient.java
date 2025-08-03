package com.api.testing.client;

import com.api.testing.config.ApiConfig;
import com.api.testing.serializer.CustomSerializer;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;


public class ApiClient {
    private static final Logger logger = LogManager.getLogger(ApiClient.class);

    public static Response get(String endpoint) {
        return get(endpoint, null);
    }

    public static Response get(String endpoint, Map<String, Object> queryParams) {
        RequestSpecification request = RestAssured.given(ApiConfig.getRequestSpec());

        if (queryParams != null) {
            request.queryParams(queryParams);
        }

        logger.info("Making GET request to: {}", endpoint);
        return request.get(endpoint);
    }

    public static Response post(String endpoint, Object requestBody) {
        RequestSpecification request = RestAssured.given(ApiConfig.getRequestSpec());

        if (requestBody != null) {
            String jsonBody = CustomSerializer.serialize(requestBody);
            request.body(jsonBody);
        }

        logger.info("Making POST request to: {}", endpoint);
        return request.post(endpoint);
    }
}