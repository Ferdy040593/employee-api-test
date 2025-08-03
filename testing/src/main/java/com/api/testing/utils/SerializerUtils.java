package com.api.testing.utils;

import com.api.testing.serializer.CustomSerializer;
import io.restassured.response.Response;

public class SerializerUtils {
    public static <T> T deserializeResponse(Response response, Class<T> clazz) {
        String responseBody = response.getBody().asString();
        return CustomSerializer.deserialize(responseBody, clazz);
    }
}
