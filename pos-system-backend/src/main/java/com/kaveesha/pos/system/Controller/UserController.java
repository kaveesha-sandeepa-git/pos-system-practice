package com.kaveesha.pos.system.Controller;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.Mapper.UserMapper;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.dto.UserDto;
import com.kaveesha.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserDto> getUserProfile(
            @RequestHeader("Authorization") String jwt
    ) throws UserException {
        User user = userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id,
            @RequestHeader("Authorization") String jwt
    ) throws UserException, Exception {
        User user = userService.getUserById(id);

        if(user == null){
            throw new UserException("User not found");
        }
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }
}
