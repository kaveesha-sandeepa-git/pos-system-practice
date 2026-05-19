package com.kaveesha.pos.system.service;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.payload.Response.AuthResponse;
import com.kaveesha.pos.system.payload.dto.UserDto;

public interface AuthService {

    AuthResponse SignUp(UserDto userDto) throws UserException;
    AuthResponse Login(UserDto userDto) throws UserException;

}
