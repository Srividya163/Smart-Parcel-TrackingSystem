package com.Parceltrakcing.User_Service.pojo;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class RegisterRequest {

    @NotBlank(message = "NAME_REQUIRED")
    @Size(max = 100, message = "NAME_TOO_LONG")
    private String name;

    @NotBlank(message = "PHONE_REQUIRED")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "PHONE_INVALID")
    private String phone;

    @NotBlank(message = "GENDER_REQUIRED")
    @Pattern (regexp = "^(?i)(MALE|FEMALE|OTHER)$", 
    message = "GENDER_INVALID")
    private String gender;

    @NotBlank(message = "EMAIL_REQUIRED")
    @Email(message = "EMAIL_INVALID")
    @Size(max = 150, message = "EMAIL_TOO_LONG")
    private String email;

    @NotBlank(message = "PASSWORD_REQUIRED")
    @Size(min = 8, max = 100, message = "PASSWORD_INVALID")
    private String password;
}