package com.api.testing.tests;

import com.api.testing.controllers.CreateEmployeeController;
import com.api.testing.controllers.GetEmployeeController;
import com.api.testing.models.employee.create.PostCreateEmployeeRequest;
import com.api.testing.models.employee.create.PostCreateEmployeeResponse;
import com.api.testing.models.employee.get.GetEmployeeResponse;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class EmployeeApiTest extends BaseTest {

    GetEmployeeController getEmployeeController = new GetEmployeeController();
    CreateEmployeeController createEmployeeController = new CreateEmployeeController();

    private PostCreateEmployeeRequest createEmployeeRequest(String name, String gender, String email, String status) {

        return PostCreateEmployeeRequest.builder()
                .name(name)
                .gender(gender)
                .email(email)
                .status(status)
                .build();

    }

    @DataProvider(name = "employeeData")
    public Object[][] getEmployeeData() {
        return new Object[][]{
                {8047572, "Devani Ganaka", "devani_ganaka@gusikowski.example", "male", "active"},
                {8047571, "Harit Mishra", "mishra_harit@marks-kozey.test", "male", "active"},
                {8047570, "Gopal Achari", "gopal_achari@schiller.test", "male", "inactive"},
                {8047569, "Jagadisha Menon", "menon_jagadisha@reichert.example", "male", "inactive"},
                {8047568, "Rukmin Varrier PhD", "rukmin_phd_varrier@macgyver-wisozk.example", "female", "active"},
                {8047567, "Avadhesh Acharya", "avadhesh_acharya@heaney.example", "male", "active"},
                {8047566, "Bilwa Embranthiri V", "v_embranthiri_bilwa@reichert.example", "female", "active"},
                {8047565, "Gajabahu Mehrotra III", "gajabahu_iii_mehrotra@kemmer.example", "female", "active"},
                {8047564, "Abhisyanta Shah Ret.", "ret_abhisyanta_shah@crist.test", "female", "active"},
                {8047563, "Dhyanesh Abbott", "abbott_dhyanesh@brakus.test", "male", "active"}
        };
    }

    @Test(description = "Test creating a new employee", dataProvider = "employeeData")
    public void testCreateEmployee(String name, String gender, String email, String status) {
        logger.info("Testing create employee endpoint");


        // Create an employee request object
        PostCreateEmployeeRequest employeeRequest = createEmployeeRequest(name, gender, email, status);

        // Call the API service
        PostCreateEmployeeResponse createEmployeeResponse = createEmployeeController.postCreateEmployeeResponse(employeeRequest);

        // Validate response
        Assert.assertTrue(createEmployeeResponse.getId() instanceof Integer);
    }

    @Test(description = "Test getting employee list")
    public void testGetEmployee() {
        logger.info("Testing get employee endpoint");

        // Call the API service
        List<GetEmployeeResponse> employeeList = getEmployeeController.getEmployeeResponse();

        // Validate response
        GetEmployeeResponse firstEmployee = employeeList.getFirst();
        String status = firstEmployee.getStatus();
        Assert.assertTrue(status.equalsIgnoreCase("active") || status.equalsIgnoreCase("inactive"));
    }
}