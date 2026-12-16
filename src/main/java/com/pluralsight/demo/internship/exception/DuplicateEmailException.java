package com.pluralsight.demo.internship.exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String email) {
        super(email + " is already in use.");
    }
}
