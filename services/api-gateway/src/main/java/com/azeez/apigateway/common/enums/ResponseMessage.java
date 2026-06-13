package com.azeez.apigateway.common.enums;

public enum ResponseMessage {
    RESOURCE_FOUNDED("Resource Founded"),
    RESOURCE_EXISTS("Resource Exists"),
    RESOURCE_NOT_EXISTS("Resource Not Exists"),
    RESOURCE_NOT_FOUND("Resource Not Founded"),
    RESOURCE_DELETED("Resource Deleted"),
    RESOURCE_UPDATED("Resource Updated"),
    RESOURCE_CREATED("Resource Created");

    private final String message;

    ResponseMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
