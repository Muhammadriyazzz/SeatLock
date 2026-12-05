package com.Riyaz.seatlock.exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String email){
            super("Email ID already exists"+ email);
    }
}
