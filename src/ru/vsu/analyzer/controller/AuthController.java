package ru.vsu.analyzer.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.vsu.analyzer.dto.AuthResponse;
import ru.vsu.analyzer.model.UserEntity;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public AuthResponse login(@AuthenticationPrincipal UserEntity user) {
        return new AuthResponse(user.getId(), user.getLogin());
    }
}
