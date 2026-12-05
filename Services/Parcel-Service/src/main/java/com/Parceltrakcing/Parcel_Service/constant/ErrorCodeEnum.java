package com.Parceltrakcing.Parcel_Service.constant;

public enum ErrorCodeEnum {

    GENERIC_ERROR("20000", "An unexpected error occurred"),
    INTERNAL_SERVER_ERROR("20001", "Internal server error"),
    PARCEL_CREATION_FAILED("20002", "Parcel creation failed"),
    INVALID_REQUEST("20003", "Invalid request"),
    PARCEL_NOT_FOUND("20004", "Parcel not found"),
    PARCEL_UPDATE_FAILED("20005", "Parcel update failed"),
    PARCEL_DELETION_FAILED("20006", "Parcel deletion failed"),
    INVALID_PARCEL_STATUS("20007", "Invalid parcel status"),
    INVALID_PARCEL_ID("20008", "Invalid parcel ID"),
    INVALID_SENDER_ID("20009", "Invalid sender ID");

    private final String errorCode;
    private final String errorMessage;

    ErrorCodeEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
