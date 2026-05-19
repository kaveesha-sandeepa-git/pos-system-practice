package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.Mapper.UserMapper;
import com.kaveesha.pos.system.configurations.JwtProvider;
import com.kaveesha.pos.system.domain.UserRole;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.Response.AuthResponse;
import com.kaveesha.pos.system.payload.dto.UserDto;
import com.kaveesha.pos.system.repository.UserRepository;
import com.kaveesha.pos.system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestAttribute;

import java.time.LocalDateTime;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserImplementation customUserImplementation;

    @Override
    public AuthResponse SignUp(UserDto userDto) throws UserException {
        User user = userRepository.findByEmail(userDto.getEmail());
        if(user != null){
            throw new UserException("Username already exists");
        }
        if(userDto.getRole().equals(UserRole.ROLE_ADMIN)){
            throw new UserException("role admin is not allowed");
        }

        User newuser = new User();
        newuser.setEmail(userDto.getEmail());
        newuser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        newuser.setRole(userDto.getRole());
        newuser.setFullName(userDto.getFullName());
        newuser.setPhone(userDto.getPhone());

        newuser.setCreatedAt(LocalDateTime.now());
        newuser.setUpdatedAt(LocalDateTime.now());
        newuser.setLastLogin(LocalDateTime.now());

        User savedUser = userRepository.save(newuser);


        Authentication authentication = new UsernamePasswordAuthenticationToken(userDto.getEmail(), userDto.getPassword());

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtProvider.generateToken(authentication);


        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage(" registration successful");
        authResponse.setUser(UserMapper.toDTO(savedUser));

        return authResponse;
    }

    @Override
    public AuthResponse Login(UserDto userDto) throws UserException {
        String email = userDto.getEmail();
        String password = userDto.getPassword();
        Authentication authentication = authenticate(email, password);


        SecurityContextHolder.getContext().setAuthentication(authentication);

//        assert authentication != null;
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        String role = authorities.iterator().next().getAuthority();

        String jwt = jwtProvider.generateToken(authentication);

        User user = userRepository.findByEmail(email);

        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage(" logged in successful");
        authResponse.setUser(UserMapper.toDTO(user));



        return authResponse;
    }

    private Authentication authenticate(String email, String password) throws UserException {

        UserDetails userDetails = customUserImplementation.loadUserByUsername(email);

        if(userDetails == null){
            throw new UserException("Email id doesn't exists" + email);
        }

        if(!passwordEncoder.matches(password, userDetails.getPassword())){
            throw new UserException("Password doesn't match");
        }




        return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
    }

    //findout what is autowired
}
