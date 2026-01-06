package org.example.utils;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

public class JsonManager {

    private static final ObjectMapper mapper = new ObjectMapper();

    public <T> List<T> readList(String json, TypeReference<List<T>> typeReference) {
        return mapper.readValue(json, typeReference);
    }

    public String toJson(Object object) {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
    }

}
