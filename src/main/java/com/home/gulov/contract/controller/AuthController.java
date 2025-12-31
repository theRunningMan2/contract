package com.home.gulov.contract.controller;

import com.home.gulov.contract.model.oauth.User;
import com.home.gulov.contract.service.oauth.CustomUserDetailsService;
import com.home.gulov.contract.service.oauth.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/sign")
    public String signUp(@RequestParam String username, @RequestParam String password) {
        var user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .role("USER")
                .build();
        userDetailsService.create(user);

        return jwtService.generateToken(user);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        var user = userDetailsService
                .loadUserByUsername(username);
        return jwtService.generateToken(user);
    }

    @GetMapping("/secure")
    public String secureEndpoint() {
        return "Access granted to secured resource";
    }
}
