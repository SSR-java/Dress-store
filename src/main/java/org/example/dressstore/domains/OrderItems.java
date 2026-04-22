package org.example.dressstore.domains;

import jakarta.persistence.*;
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
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dbSeq")
    @SequenceGenerator(
            name = "dbSeq",
            sequenceName = "orderitems_ds_seq",
            allocationSize = 1
    )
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
