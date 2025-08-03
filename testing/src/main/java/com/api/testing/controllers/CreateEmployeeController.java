package com.api.testing.controllers;

import com.api.testing.client.EmployeeApiClient;
import com.api.testing.models.employee.create.PostCreateEmployeeRequest;
import com.api.testing.models.employee.create.PostCreateEmployeeResponse;
import com.api.testing.utils.SerializerUtils;
import io.restassured.response.Response;

public class CreateEmployeeController {

    public PostCreateEmployeeResponse postCreateEmployeeResponse(PostCreateEmployeeRequest postCreateEmployeeRequest) {
        Response response = EmployeeApiClient.postCreateEmployeeClient(postCreateEmployeeRequest);
        return SerializerUtils.deserializeResponse(response, PostCreateEmployeeResponse.class);
    }
}
