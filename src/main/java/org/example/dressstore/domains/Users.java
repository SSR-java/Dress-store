package org.example.dressstore.domains;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

/**
 * User is the base domain it can be admin or
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Users {

    private BigInteger id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String address;
    private String role;

}

