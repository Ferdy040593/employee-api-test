package com.api.testing.endpoints.post;

import com.api.testing.endpoints.BaseEndpoints;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CreateEmployeeEndpoints extends BaseEndpoints {
    public CreateEmployeeEndpoints() {
        this.path = "/public/v2/users";
    }
}
