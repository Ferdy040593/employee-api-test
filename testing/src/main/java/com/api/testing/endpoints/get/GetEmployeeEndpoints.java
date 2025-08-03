package com.api.testing.endpoints.get;

import com.api.testing.endpoints.BaseEndpoints;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class GetEmployeeEndpoints extends BaseEndpoints {
    public GetEmployeeEndpoints() {
        this.path = "/public/v2/users";
    }
}
