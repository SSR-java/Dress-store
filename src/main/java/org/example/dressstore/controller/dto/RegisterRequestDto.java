package org.example.dressstore.controller.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegisterRequestDto {
    private String name;
    private String email;
    private String password;
    private String phone;
    private String address;
}
