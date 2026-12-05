package com.Parceltrakcing.User_Service.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    private UserResponse user;
    private String accessToken;
    private String tokenType;
}
