package com.kaveesha.pos.system.Controller;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.payload.Response.AuthResponse;
import com.kaveesha.pos.system.payload.dto.UserDto;
import com.kaveesha.pos.system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signupHandler(
            @RequestBody UserDto userDto
    ) throws UserException
    {
        return ResponseEntity.ok(
                authService.SignUp(userDto)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginHandler(
            @RequestBody UserDto userDto
    ) throws UserException
    {
        return ResponseEntity.ok(
                authService.Login(userDto)
        );
    }


}
