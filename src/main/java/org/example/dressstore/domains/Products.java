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
public class Products {

    private BigInteger productId;
    private String productName;
    private String category;
    private String brand;
    private BigDecimal price;
    private String size;
    private String color;
    private Integer stock;
    private String productDescription;
    private LocalDateTime createdDate;

}
