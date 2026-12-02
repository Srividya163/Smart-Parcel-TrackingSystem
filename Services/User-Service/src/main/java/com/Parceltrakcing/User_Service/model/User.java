package com.Parceltrakcing.User_Service.model;
import lombok.Data;

@Data
public class User {
    private String userId;
    private String name;
    private String phone;
    private String role;
    private String gender;
    private String email;
    private String password;
}