package com.Parceltrakcing.Parcel_Service.exception;

import com.Parceltrakcing.Parcel_Service.constant.ErrorCodeEnum;
import com.Parceltrakcing.Parcel_Service.pojo.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {

    @Test
    void handleParcelServiceExceptionReturnsErrorDetailsAndStatus() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        ParcelServiceException exception = new ParcelServiceException(
                ErrorCodeEnum.PARCEL_CREATION_FAILED.getErrorCode(),
                ErrorCodeEnum.PARCEL_CREATION_FAILED.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );

        ResponseEntity<ErrorResponse> response = handler.handleParcelServiceException(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(ErrorCodeEnum.PARCEL_CREATION_FAILED.getErrorCode(), response.getBody().getErrorCode());
        assertEquals(ErrorCodeEnum.PARCEL_CREATION_FAILED.getErrorMessage(), response.getBody().getErrorMessage());
    }
}
