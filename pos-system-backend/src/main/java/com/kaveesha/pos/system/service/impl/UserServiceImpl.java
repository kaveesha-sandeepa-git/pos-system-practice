package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.configurations.JwtProvider;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.repository.UserRepository;
import com.kaveesha.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;

    @Override
    public User getUserFromJwtToken(String token) throws UserException {

        String email = jwtProvider.getEmailFromToken(token);
        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new UserException("invalid token");
        }
        return user;
    }

    @Override
    public User getCurrentUser() throws UserException {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getCurrentUserByEmail(String email) throws UserException {


        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getUserById(Long id) throws UserException, Exception {
        return userRepository.findById(id).orElseThrow(() -> new Exception("user not found!"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

}
