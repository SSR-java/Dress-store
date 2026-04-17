package org.example.dressstore.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.BigInteger;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AddToCartRequestDto {
    private BigInteger userId;
    private BigInteger productId;
    private Integer quantity;
}
