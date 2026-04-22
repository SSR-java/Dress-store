package org.example.dressstore.domains;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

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
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dbSeq")
    @SequenceGenerator(
            name = "dbSeq",
            sequenceName = "users_ds_seq",
            allocationSize = 1
    )
    private BigInteger id;

    @Column(
            nullable = false,
            length = 100
    )
    private String name;

    @Column(
            nullable = false,
            length = 100,
            unique = true
    )
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(
            nullable = false,
            length = 15,
            unique = true
    )
    private String phone;

    @Column(nullable = false)
    private String address;

    @Column(
            nullable = false,
            length = 20
    )
    private String role;

}

