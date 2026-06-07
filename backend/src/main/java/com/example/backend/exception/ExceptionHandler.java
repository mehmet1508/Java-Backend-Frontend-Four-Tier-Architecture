package com.example.backend.exception;

public @interface ExceptionHandler {
    Class<ResourceAlreadyExistsException> value();
}
