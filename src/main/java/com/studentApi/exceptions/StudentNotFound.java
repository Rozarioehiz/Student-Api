package com.studentApi.exceptions;

public class StudentNotFound extends Exception {
    public StudentNotFound(String message) {
        super(message);
    }
}