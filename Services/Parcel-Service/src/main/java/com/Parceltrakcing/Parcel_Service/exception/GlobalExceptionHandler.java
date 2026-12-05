package com.Parceltrakcing.Parcel_Service.exception;

import com.Parceltrakcing.Parcel_Service.constant.ErrorCodeEnum;
import com.Parceltrakcing.Parcel_Service.pojo.ErrorResponse;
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
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        log.warn("Parcel request validation failed", ex);

        FieldError fieldError = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .orElse(null);
        String errorMessage = fieldError == null
                ? ErrorCodeEnum.INVALID_REQUEST.getErrorMessage()
                : fieldError.getDefaultMessage();

        ErrorResponse response = new ErrorResponse(
                ErrorCodeEnum.INVALID_REQUEST.getErrorCode(),
                errorMessage
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(ParcelServiceException.class)
    public ResponseEntity<ErrorResponse> handleParcelServiceException(ParcelServiceException ex) {
        log.warn("Parcel service exception: {}", ex.getErrorMessage());

        ErrorResponse response = new ErrorResponse(ex.getErrorCode(), ex.getErrorMessage());
        return ResponseEntity.status(ex.getHttpStatus()).body(response);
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
