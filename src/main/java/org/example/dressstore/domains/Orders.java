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
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity(name = "ordersDS")
public class Orders {

    @Id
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
