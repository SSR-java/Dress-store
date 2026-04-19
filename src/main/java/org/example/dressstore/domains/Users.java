package org.example.dressstore.domains;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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

@Entity(name = "usersDS")
public class Users {

    @Id
    @Column
    private BigInteger id;

    @Column
    private String name;

    @Column
    private String email;

    @Column
    private String password;

    @Column
    private String phone;

    @Column
    private String address;

    @Column
    private String role;

}

