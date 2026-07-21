package org.example.springsample.controller;

import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.example.springsample.dto.TestLoginRequestDto;
import org.example.springsample.entity.UserEntity;
import org.example.springsample.repository.UserRepository;
import org.example.springsample.service.JwtServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtServiceImpl jwtService;

    @PreAuthorize("permitAll()")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody TestLoginRequestDto loginRequestDto) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        UserEntity user = userRepository.findByUsername(loginRequestDto.getUsername());

        if (user == null) {
            throw new UsernameNotFoundException("Пользователь " + loginRequestDto.getUsername() + " не найден!");
        }

        List<String> roles = user.getRoles().stream().toList();

        String token = jwtService.generateToken(user.getUsername(), roles);

        return new ResponseEntity<>(token, HttpStatus.OK);
    }

}
