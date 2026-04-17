package org.example.dressstore.domains;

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
public class OrderItems {

    private BigInteger Id;
    private BigInteger orderId;
    private BigInteger productId;
    private Integer quantity;
    private BigDecimal price;

}
