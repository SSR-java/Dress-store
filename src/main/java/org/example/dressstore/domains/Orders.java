package org.example.dressstore.domains;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity(name = "ordersDS")
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dbSeq")
    @SequenceGenerator(
            name = "dbSeq",
            sequenceName = "orders_ds_seq",
            allocationSize = 1
    )
    private BigInteger orderId;

    @Column(
            nullable = false
    )
    private BigInteger userId;

    @Column(
            nullable = false
    )
    private LocalDateTime orderDate;

    @Column(
            nullable = false,
            length = 12
    )
    private BigDecimal totalAmount;

    @Column(
            nullable = false,
            length = 20
    )
    private String orderStatus;

}
