package com.jaya.data;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class JsonReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private JsonReader(){}
    public static List<LoginCase> readLoginCases(Path path){
        try{
            return MAPPER.readValue(path.toFile(), new TypeReference<List<LoginCase>>() {
            });
        } catch (IOException e) {
            throw new TestDataException("Could not parse JSON test data: " + path, e);
        }
    }
}
