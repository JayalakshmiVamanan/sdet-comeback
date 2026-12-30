package com.jaya.data;

public class TestDataException extends RuntimeException{
    public TestDataException(String message){
        super(message);
    }

    public TestDataException(String message, Throwable cause){
        super(message, cause);
    }
}


