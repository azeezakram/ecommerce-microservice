package com.azeez.paymentservice.common.template;

import java.time.LocalDateTime;

public record ErrorResponseBody<T>(int status, T message, LocalDateTime timestamp) {
    public ErrorResponseBody(int status, T message) {
        this(status, message, LocalDateTime.now());
    }
}

