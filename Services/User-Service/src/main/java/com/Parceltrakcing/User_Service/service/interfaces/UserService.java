package com.Parceltrakcing.User_Service.service.interfaces;

import com.Parceltrakcing.User_Service.pojo.LoginRequest;
import com.Parceltrakcing.User_Service.pojo.RegisterRequest;
import com.Parceltrakcing.User_Service.pojo.UserRequest;
import com.Parceltrakcing.User_Service.pojo.UserResponse;

public interface UserService {

    public UserResponse registerUser(RegisterRequest request);

    public UserResponse loginUser(LoginRequest request);

    public UserResponse getUser(UserRequest request);
}

