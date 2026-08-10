package com.tekpyrimed.ems.exception;

public class StorageFullException extends RuntimeException {

    public StorageFullException(String message) {
        super(message);
    }
}