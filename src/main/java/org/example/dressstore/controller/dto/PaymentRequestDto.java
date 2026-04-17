package org.example.dressstore.controller.dto;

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
public class PaymentRequestDto {
    private BigInteger orderId;
    private BigDecimal amount;
    private String method;
}
