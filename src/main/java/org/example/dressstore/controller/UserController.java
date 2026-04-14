package org.example.dressstore.controller;

import org.example.dressstore.controller.dto.RegisterRequestDto;
import org.example.dressstore.domains.Users;
import org.example.dressstore.services.UserService;
import org.example.dressstore.helper.validator.RequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    RequestValidator requestValidator;

    @PostMapping("/register")
    ResponseEntity<?> register(@RequestBody RegisterRequestDto requestDto){
        Users user = requestValidator.getValidRegisterRequest(requestDto);
        userService.register(user);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    ResponseEntity<?> login(@RequestParam String username, @RequestParam String password){
        userService.login(username, password);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    ResponseEntity<?> user(@RequestParam Integer id){
        userService.getUserProfile(id);
        return ResponseEntity.ok().build();
    }

}
