package ru.vsu.analyzer.controller;

import org.springframework.web.bind.annotation.*;
import ru.vsu.analyzer.dto.*;
import ru.vsu.analyzer.model.UserEntity;
import ru.vsu.analyzer.service.AtmService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AtmService service;
    public AuthController(AtmService service) { this.service = service; }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody UserRequest req) {
        UserEntity user = service.login(req.login, req.password);
        return new AuthResponse(user.getId(), user.getLogin());
    }
}
