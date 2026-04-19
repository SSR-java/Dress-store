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
 * Cart is used by user for adding liked items.
 * This cart is also invoked by user.
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity(name="cartDS")
public class Cart {

    @Id
    private BigInteger id;

    @Column
    private BigInteger userId;

    @Column
    private BigInteger productId;

    @Column
    private Integer quantity;
}
