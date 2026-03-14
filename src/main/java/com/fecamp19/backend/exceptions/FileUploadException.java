package com.fecamp19.backend.exceptions;

public class FileUploadException extends RuntimeException {

    public FileUploadException(String message) {
        super(message);
    }
}
