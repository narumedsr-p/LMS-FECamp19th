package com.fecamp19.backend.exceptions;

public class DuplicateQuestionException extends RuntimeException {
    public DuplicateQuestionException() {
        super("This question already exists");
    }

    public DuplicateQuestionException(String message) {
        super(message);
    }
}

