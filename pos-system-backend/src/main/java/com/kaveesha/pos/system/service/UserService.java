package com.kaveesha.pos.system.service;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.models.User;

import java.util.List;

public interface UserService {

    User getUserFromJwtToken(String token) throws UserException;
    User getCurrentUser() throws UserException;
    User getCurrentUserByEmail(String email) throws UserException;
    User getUserById(Long id) throws UserException, Exception;

    List<User> getAllUsers();

}
