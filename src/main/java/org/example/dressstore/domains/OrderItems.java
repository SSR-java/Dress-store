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

    @Column
    private BigInteger orderId;

    @Column
    private BigInteger productId;

    @Column
    private Integer quantity;

    @Column
    private BigDecimal price;

}
