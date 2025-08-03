package com.api.testing.controllers;

import com.api.testing.client.EmployeeApiClient;
import com.api.testing.models.employee.get.GetEmployeeResponse;
import com.api.testing.utils.SerializerUtils;
import io.restassured.response.Response;

import java.util.List;

public class GetEmployeeController {

    public List<GetEmployeeResponse> getEmployeeResponse() {
        Response response = EmployeeApiClient.getEmployeeClient();
        return List.of(SerializerUtils.deserializeResponse(response, GetEmployeeResponse[].class));
    }
}
