package org.example.dressstore.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dressstore.controller.dto.LoginRequestDto;
import org.example.dressstore.controller.dto.RegisterRequestDto;
import org.example.dressstore.domains.Users;
import org.example.dressstore.services.UserService;
import org.example.dressstore.validator.RequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    RequestValidator requestValidator;


    @PostMapping("/register")
    ResponseEntity<String> register(@RequestBody RegisterRequestDto requestDto){
        Users user = requestValidator.getValidRegisterRequest(requestDto);
        userService.register(user);
        return ResponseEntity.ok("User Registered");
    }

    @PostMapping("/login")
    ResponseEntity<String> login(@RequestBody LoginRequestDto dto,  HttpServletRequest request){
        userService.login(dto.getUsername(), dto.getPassword() , request);
        return ResponseEntity.ok("Login Successfully");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/{id}")
    public ResponseEntity<?> user(@PathVariable("id") Integer id) {
        userService.getUserProfile(id);
        return ResponseEntity.ok().build();
    }
}
