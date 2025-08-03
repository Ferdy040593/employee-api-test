package com.api.testing.endpoints;

import lombok.Data;

@Data
public class BaseEndpoints {
    protected String path;
    protected String queryParams;
    protected String httpMethod;
}
