package com.kaveesha.pos.system.payload.Response;

import com.kaveesha.pos.system.payload.dto.UserDto;
import lombok.Data;

@Data
public class AuthResponse {

    private String jwt;
    private String message;
    private UserDto user;

}
