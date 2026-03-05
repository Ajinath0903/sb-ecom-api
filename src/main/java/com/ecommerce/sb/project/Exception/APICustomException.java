package com.ecommerce.sb.project.Exception;

public class APICustomException extends RuntimeException {
     private  static final long serialVersionUID= 1l;

    public APICustomException() {
    }

    public APICustomException(String message) {
        super(message);
    }
}
