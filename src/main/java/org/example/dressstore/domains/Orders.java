package org.example.dressstore.domains;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Orders {

    private BigInteger orderId;
    private BigInteger userId;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private String orderStatus;

}
