package com.Parceltrakcing.User_Service.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import com.Parceltrakcing.User_Service.pojo.RegisterRequest;
import com.Parceltrakcing.User_Service.pojo.UserResponse;
import com.Parceltrakcing.User_Service.service.interfaces.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@RestController
@RequestMapping("/v2")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/registers")
    public UserResponse registerUser(
            @Valid @RequestBody RegisterRequest request) {

        log.info("Creating user request");

        UserResponse response = userService.registerUser(request);

        log.info("User registration completed");

        return response;
    }
}
