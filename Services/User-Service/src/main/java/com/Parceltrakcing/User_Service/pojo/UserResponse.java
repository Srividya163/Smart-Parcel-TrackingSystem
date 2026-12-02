package com.Parceltrakcing.User_Service.pojo;
import lombok.Data;

@Data
public class UserResponse {
    private String userId;
    private String name;
    private String phone;
    private String role;
    private String gender;
    private String email;
}