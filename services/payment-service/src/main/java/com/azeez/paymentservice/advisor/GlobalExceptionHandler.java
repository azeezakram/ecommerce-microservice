package com.azeez.paymentservice.advisor;

import com.azeez.paymentservice.common.exception.BusinessException;
import com.azeez.paymentservice.common.exception.ResourceNotFoundException;
import com.azeez.paymentservice.common.template.ErrorResponseBody;
import feign.FeignException;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.ObjectMapper;
import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseBody<HashMap<String, String>>> handleValidationError(MethodArgumentNotValidException ex) {
        var errors = new HashMap<String, String>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            var fieldName = ((FieldError) error).getField();
            var errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return ResponseEntity.badRequest().body(
                new ErrorResponseBody<>(
                        HttpStatus.BAD_REQUEST.value(),
                        errors
                )
        );
    }

    @ExceptionHandler(FeignException.BadRequest.class)
    public ResponseEntity<ErrorResponseBody<String>> handleFeignBadRequest(FeignException.BadRequest ex) {

        ObjectMapper mapper = new ObjectMapper();
        ErrorResponseBody<?> error =
                mapper.readValue(ex.contentUTF8(), ErrorResponseBody.class);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErrorResponseBody<>(
                        error.status(),
                        error.message().toString()
                )
        );
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponseBody<String>> handleBusinessException(BusinessException ex) {
        return new ResponseEntity<>(
                new ErrorResponseBody<>(
                        HttpStatus.EXPECTATION_FAILED.value(),
                        ex.getMessage()
                ),
                HttpStatus.EXPECTATION_FAILED
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseBody<String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>(
                new ErrorResponseBody<>(
                        HttpStatus.BAD_REQUEST.value(),
                        ex.getMessage()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponseBody<String>> handleValidationException(ValidationException ex) {
        return new ResponseEntity<>(
                new ErrorResponseBody<>(
                        HttpStatus.BAD_REQUEST.value(),
                        ex.getMessage()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

//    @ExceptionHandler(InvalidCredentialException.class)
//    public ResponseEntity<ErrorResponseBody> handleInvalidCredentialException(InvalidCredentialException ex) {
//        return new ResponseEntity<>(
//                new ErrorResponseBody(
//                        HttpStatus.UNAUTHORIZED.value(),
//                        ex.getMessage()
//                ),
//                HttpStatus.UNAUTHORIZED
//        );
//
//    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseBody<String>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        new ErrorResponseBody<>(
                                HttpStatus.NOT_FOUND.value(),
                                ex.getMessage()
                        )
                );
    }

    @ExceptionHandler(FeignException.NotFound.class)
    public ResponseEntity<ErrorResponseBody<String>> handleFeignNotFound(FeignException.NotFound ex) {

        ObjectMapper mapper = new ObjectMapper();
        ErrorResponseBody<?> error =
                mapper.readValue(ex.contentUTF8(), ErrorResponseBody.class);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponseBody<>(
                        error.status(),
                        error.message().toString()
                )
        );
    }

//    @ExceptionHandler(ResourceAlreadyExistsException.class)
//    public ResponseEntity<ErrorResponseBody> handleResourceAlreadyExistsException(ResourceAlreadyExistsException ex) {
//        return ResponseEntity
//                .status(HttpStatus.CONFLICT)
//                .body(
//                        new ErrorResponseBody(
//                                HttpStatus.CONFLICT.value(),
//                                ex.getMessage()
//                        )
//                );
//    }


    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ErrorResponseBody<?>> handleFeignException(FeignException ex) {

        try {
            ObjectMapper mapper = new ObjectMapper();

            ErrorResponseBody<?> error =
                    mapper.readValue(ex.contentUTF8(), ErrorResponseBody.class);

            return ResponseEntity.status(error.status()).body(error);

        } catch (Exception e) {
            return ResponseEntity.status(ex.status()).body(
                    new ErrorResponseBody<>(
                            ex.status(),
                            "Downstream service error"
                    )
            );
        }
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseBody<String>> handleServerError(Exception ex) {

        return ResponseEntity.internalServerError()
                .body(
                        new ErrorResponseBody<>(
                                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                                ex.getMessage()
                        )
                );
    }
}

