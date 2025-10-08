package com.amazon.amazon_backend_sample.exception;

public class RequestedQuantityNotAvailableException extends Exception{

    public RequestedQuantityNotAvailableException(String message){
        super(message);
    }
}
