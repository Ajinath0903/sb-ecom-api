package com.ecommerce.sb.project.Exception;

public class ResourceNotFoundexception extends RuntimeException {
    String resouceName;
    String fieldName;
    String field;
    Long fieldId;

    public ResourceNotFoundexception(String resouceName, String fieldName, String field, Long fieldId) {
        super(String.format("%s not found with %s: %s", resouceName, fieldName, field));
        this.resouceName = resouceName;
        this.fieldName = fieldName;
        this.field = field;
        this.fieldId = fieldId;
    }
    public ResourceNotFoundexception(String resouceName, String fieldName, long field) {
        super(String.format("%s not found with %s: %s", resouceName, fieldName, field));
        this.resouceName = resouceName;
        this.fieldName = fieldName;
        this.field = String.valueOf(field);
    }

    public ResourceNotFoundexception() {
    }

}
