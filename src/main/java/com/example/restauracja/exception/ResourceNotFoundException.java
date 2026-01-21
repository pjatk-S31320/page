package com.example.restauracja.exception;

import java.util.UUID;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resourceName, UUID id) {
        super("%s with id %s not found".formatted(resourceName, id));
    }
}
