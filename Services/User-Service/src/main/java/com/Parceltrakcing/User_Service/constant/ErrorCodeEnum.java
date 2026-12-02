package com.Parceltrakcing.User_Service.constant;

public enum ErrorCodeEnum {

    //generic error codes
    GENERIC_ERROR("10000","An unexpected error occurred"),
    INTERNAL_SERVER_ERROR("10001", "Internal server error"),

    //user error codes
    USER_ALREADY_EXISTS("10002", "User already exists"),
    INVALID_CREDENTIALS("10003", "Invalid credentials"),
    USER_NOT_FOUND("10004","User not found"),
    USER_REGISTRATION_FAILED("10005", "User registration failed"),

    //validation error codes
    NAME_REQUIRED("10006", "Name is required"),
    NAME_TOO_LONG("10007", "Name is too long"),
    PHONE_REQUIRED("10008", "Phone number is required"),
    PHONE_INVALID("10009", "Phone number is invalid"),
    GENDER_REQUIRED("10010", "Gender is required"),
    GENDER_INVALID("10016", "Gender is invalid"),
    EMAIL_REQUIRED("10011", "Email is required"),
    EMAIL_INVALID("10012", "Email is invalid"),
    EMAIL_TOO_LONG("10013", "Email is too long"),
    PASSWORD_REQUIRED("10014", "Password is required"),
    PASSWORD_INVALID("10015", "Password is invalid");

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


