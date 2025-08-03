package com.api.testing.client;

import com.api.testing.endpoints.get.GetEmployeeEndpoints;
import com.api.testing.endpoints.post.CreateEmployeeEndpoints;
import com.api.testing.models.employee.create.PostCreateEmployeeRequest;
import io.restassured.response.Response;

public class EmployeeApiClient {
    private static final CreateEmployeeEndpoints createEmployeeEndpoints = new CreateEmployeeEndpoints();
    private static final GetEmployeeEndpoints getEmployeeEndpoints = new GetEmployeeEndpoints();

    public static Response getEmployeeClient() {
        return ApiClient.get(getEmployeeEndpoints.getPath());
    }

    public static Response postCreateEmployeeClient(PostCreateEmployeeRequest postCreateEmployeeRequest) {
        return ApiClient.post(createEmployeeEndpoints.getPath(), postCreateEmployeeRequest);
    }
}