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

@Entity(name = "productsDS")
public class Products {

    @Id
    private BigInteger productId;

    @Column
    private String productName;

    @Column
    private String category;

    @Column
    private String brand;

    @Column
    private BigDecimal price;

    @Column
    private String size;

    @Column
    private String color;

    @Column
    private Integer stock;

    @Column
    private String productDescription;

    @Column
    private LocalDateTime createdDate;

}
