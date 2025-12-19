package com.digi.exceptions;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String errormessage){
        super(errormessage);
    }
}
