package com.maverick.tasks.Task3_2.exceptions;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String message)
    {
        super(message);
    }
}
