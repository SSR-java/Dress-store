package org.example.dressstore.domains;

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
public class Payments {

    private BigInteger id;
    private BigInteger orderId;
    private BigDecimal amount;
    private String method;
    private String status;
    private LocalDateTime paymentDate;

}
