package com.exemplo.api.security.auth;

import com.exemplo.api.security.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<?> authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getNomeDeUsuario(), authRequest.getSenha()));

            if (authentication.isAuthenticated()) {
                String token = jwtService.generateToken(authRequest.getNomeDeUsuario());
                return ResponseEntity.ok().body(Map.of("token", token));
            } else {
                return ResponseEntity.status(401).body(Map.of("erro", "Credenciais inválidas."));
            }
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body(Map.of("erro", "Credenciais inválidas."));
        }
    }
}