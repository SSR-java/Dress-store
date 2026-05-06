package org.example.dressstore.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.example.dressstore.controller.dto.LoginRequestDto;
import org.example.dressstore.controller.dto.RegisterRequestDto;
import org.example.dressstore.domains.Users;
import org.example.dressstore.services.UserService;
import org.example.dressstore.validator.RequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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

    @GetMapping("/{id}")
    ResponseEntity<?> user(@RequestParam Integer id){
        userService.getUserProfile(id);
        return ResponseEntity.ok().build();
    }
}
