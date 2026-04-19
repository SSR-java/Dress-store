package org.example.dressstore.domains;

import jakarta.persistence.Entity;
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

    private BigInteger orderId;
    private BigInteger userId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private String orderStatus;

}
