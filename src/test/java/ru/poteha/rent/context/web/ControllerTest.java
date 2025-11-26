package ru.poteha.rent.context.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

public abstract class ControllerTest {
    @Autowired
    protected ObjectMapper mapper;
    @Autowired
    protected MockMvc mock;

    protected byte[] toJsonBytes(Object object) {
        return mapper.writeValueAsBytes(object);
    }

    protected String toJsonString(Object object) {
        return mapper.writeValueAsString(object);
    }

    protected <T> T fromJsonBytes(byte[] jsonBytes, Class<T> clazz) {
        return mapper.readValue(jsonBytes, clazz);
    }

    protected <T> T fromJsonString(String jsonString, Class<T> clazz) {
        return mapper.readValue(jsonString, clazz);
    }
}
