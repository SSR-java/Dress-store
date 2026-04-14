package org.example.dressstore.domains;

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
public class Cart {

    private BigInteger id;
    private BigInteger userId;
    private BigInteger productId;
    private Integer quantity;
}
