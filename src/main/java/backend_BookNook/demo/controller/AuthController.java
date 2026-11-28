package backend_BookNook.demo.controller;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import backend_BookNook.demo.dto.*;
import backend_BookNook.demo.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public AuthResponse registrar(
            @Valid @RequestBody RegisterRequest request) {
        return service.registrar(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request) {
        return service.login(request);
    }
}