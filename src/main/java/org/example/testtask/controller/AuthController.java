package org.example.testtask.controller;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.testtask.dto.LoginRequest;
import org.example.testtask.dto.LoginResponse;
import org.example.testtask.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    @PostMapping("/login")
    public LoginResponse auth(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

}
