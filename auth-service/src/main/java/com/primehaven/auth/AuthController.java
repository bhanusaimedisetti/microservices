package com.primehaven.auth;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    private final UserRepository users;
    private final JwtService jwt;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepository users, JwtService jwt,
                          BCryptPasswordEncoder encoder) {
        this.users = users;
        this.jwt = jwt;
        this.encoder = encoder;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody AuthDtos.RegisterRequest request) {
        if (users.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Public registration can create USER accounts only.
        String role = request.role() == null ? "USER" : request.role().toUpperCase();
        if (!role.equals("USER")) {
            throw new IllegalArgumentException("Public registration supports USER role only");
        }

        users.save(new AppUser(
                request.username(),
                encoder.encode(request.password()),
                role
        ));

        return "User registered successfully";
    }

    @PostMapping("/login")
    public AuthDtos.AuthResponse login(@Valid @RequestBody AuthDtos.LoginRequest request) {
        AppUser user = users.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid username or password"));

        if (!encoder.matches(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        String token = jwt.generateToken(user.getUsername(), user.getRole());

        return new AuthDtos.AuthResponse(
                token, "Bearer", user.getUsername(), user.getRole()
        );
    }
}
