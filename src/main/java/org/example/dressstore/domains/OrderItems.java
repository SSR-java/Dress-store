package org.example.dressstore.domains;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.BigInteger;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity(name = "orderitemsDS")
public class OrderItems {

    @Id
    private BigInteger Id;

    @Column(
            nullable = false
    )
    private BigInteger orderId;

    @Column(
            nullable = false
    )
    private BigInteger productId;

    @Column(
            nullable = false
    )
    private Integer quantity;

    @Column(
            nullable = false,
            length = 12
    )
    private BigDecimal price;

}
