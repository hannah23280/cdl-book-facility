package com.cdl.facility.bookApi.exception;

public class InvalidBookParameterException extends RuntimeException{
    public InvalidBookParameterException(String errorMsg){
        super(errorMsg);
    }
}
