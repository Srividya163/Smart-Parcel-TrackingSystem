package com.Parceltrakcing.User_Service.exception;

import com.Parceltrakcing.User_Service.constant.ErrorCodeEnum;
import com.Parceltrakcing.User_Service.pojo.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidException(
            MethodArgumentNotValidException ex) {

        log.error("Validation error occurred: {}", ex.getMessage());

        FieldError fieldError = ex.getBindingResult()
                .getFieldErrors()
                .get(0);

        ErrorCodeEnum errorCodeEnum = ErrorCodeEnum.valueOf(
                fieldError.getDefaultMessage()
        );

        ErrorResponse response = new ErrorResponse(
                errorCodeEnum.getErrorCode(),
                errorCodeEnum.getErrorMessage()
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(UserValidationException.class)
    public ResponseEntity<ErrorResponse> handleUserValidationException(UserValidationException ex) {

        log.error("User validation exception: {}", ex.getErrorMessage());

        ErrorResponse response = new ErrorResponse(
                ex.getErrorCode(),
                ex.getErrorMessage()
        );

        return new ResponseEntity<>(response, ex.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {

        log.error("Unexpected exception occurred", ex);

        ErrorResponse response = new ErrorResponse(
                ErrorCodeEnum.INTERNAL_SERVER_ERROR.getErrorCode(),
                ErrorCodeEnum.INTERNAL_SERVER_ERROR.getErrorMessage()
        );

        return ResponseEntity.internalServerError().body(response);
    }
}