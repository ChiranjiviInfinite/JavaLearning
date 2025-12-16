package com.chiranjivi.BasicCRUD.exception;

public class InvalidEmployeeIdException extends RuntimeException{

    public InvalidEmployeeIdException(String message){
        super(message);
    }
}
