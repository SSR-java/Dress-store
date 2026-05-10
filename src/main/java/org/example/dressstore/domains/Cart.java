package org.example.dressstore.domains;

import jakarta.persistence.*;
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
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dbSeq")
    @SequenceGenerator(
            name = "dbSeq",
            sequenceName = "cart_ds_seq",
            allocationSize = 1
    )
    private BigInteger id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Products product;

    @Column(
            nullable = false
    )
    private Integer quantity;
}
