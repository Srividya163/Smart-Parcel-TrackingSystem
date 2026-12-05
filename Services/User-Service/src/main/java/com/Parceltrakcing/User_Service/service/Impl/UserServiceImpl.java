package com.Parceltrakcing.User_Service.service.Impl;

import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Parceltrakcing.User_Service.model.User;
import com.Parceltrakcing.User_Service.pojo.LoginRequest;
import com.Parceltrakcing.User_Service.pojo.RegisterRequest;
import com.Parceltrakcing.User_Service.pojo.UserRequest;
import com.Parceltrakcing.User_Service.pojo.UserResponse;
import com.Parceltrakcing.User_Service.pojo.LoginResponse;
import com.Parceltrakcing.User_Service.service.interfaces.UserService;
import com.Parceltrakcing.User_Service.repository.interfaces.UserRepository;

import com.Parceltrakcing.User_Service.constant.ErrorCodeEnum;
import com.Parceltrakcing.User_Service.exception.UserValidationException;
import org.springframework.http.HttpStatus;
import com.Parceltrakcing.User_Service.Util.JwtUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@RequiredArgsConstructor 
@Service 
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
/*
* This class implements the UserService interface and 
* provides the business logic for user-related operations.
 */
    @Override
    public UserResponse registerUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Email is already registered");
            throw new UserValidationException(
                ErrorCodeEnum.USER_ALREADY_EXISTS.getErrorCode(),
                ErrorCodeEnum.USER_ALREADY_EXISTS.getErrorMessage(),
                HttpStatus.CONFLICT
            );
        }
        
        log.info("Registering new user: {}", request.getEmail());
        User user = new User();
        user.setUserId(UUID.randomUUID().toString());
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setRole("CUSTOMER");
        user.setGender(request.getGender());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        if (userRepository.saveUser(user) != 1) {
            throw new UserValidationException(
                ErrorCodeEnum.USER_REGISTRATION_FAILED.getErrorCode(),
                ErrorCodeEnum.USER_REGISTRATION_FAILED.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }

        log.info("User registered successfully");
        return toUserResponse(user);
    }

    @Override
    public LoginResponse loginUser(LoginRequest request) {
        log.info("Processing login request");

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserValidationException(
                    ErrorCodeEnum.INVALID_CREDENTIALS.getErrorCode(),
                    ErrorCodeEnum.INVALID_CREDENTIALS.getErrorMessage(),
                    HttpStatus.UNAUTHORIZED
                ));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UserValidationException(
                ErrorCodeEnum.INVALID_CREDENTIALS.getErrorCode(),
                ErrorCodeEnum.INVALID_CREDENTIALS.getErrorMessage(),
                HttpStatus.UNAUTHORIZED
            );
        }
        String token = jwtUtil.generateToken(user);

        return new LoginResponse(
                toUserResponse(user),
                token,
                "Bearer"
        );
    }

    @Override
    public UserResponse getUser(UserRequest request) {
        log.info("Fetching user: {}", request.getUserId());

        User user = userRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new UserValidationException(
                    ErrorCodeEnum.USER_NOT_FOUND.getErrorCode(),
                    ErrorCodeEnum.USER_NOT_FOUND.getErrorMessage(),
                    HttpStatus.NOT_FOUND
                ));

        return toUserResponse(user);
    }

    private UserResponse toUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setUserId(user.getUserId());
        response.setName(user.getName());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        response.setGender(user.getGender());
        response.setEmail(user.getEmail());
        return response;
    }

}
