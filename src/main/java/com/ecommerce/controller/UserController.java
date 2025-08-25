package com.ecommerce.controller;

import com.ecommerce.entity.User;
import com.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;

    @GetMapping("/getUserByJwtToken")
    public ResponseEntity<User> findUserByJwtTokenHandler(
            @RequestHeader("Authorization") String jwt
    ) throws Exception{

        User user=userService.findUserByJwtToken(jwt);

        return ResponseEntity.ok(user);


    }

}
