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

@Entity(name = "productsDS")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dbSeq")
    @SequenceGenerator(
            name = "dbSeq",
            sequenceName = "products_ds_seq",
            allocationSize = 1
    )
    private BigInteger productId;

    @Column(
            nullable = false,
            length = 150
    )
    private String productName;

    @Column(
            nullable = false,
            length = 100
    )
    private String category;

    @Column(
            nullable = false,
            length = 100
    )
    private String brand;

    @Column(
            nullable = false,
            length = 12
    )
    private BigDecimal price;

    @Column(
            nullable = false,
            length = 20
    )
    private String productSize;

    @Column(
            nullable = false,
            length = 50
    )
    private String color;

    @Column(
            nullable = false
    )
    private Integer stock;

    @Column(
            nullable = false
    )
    private String productDescription;

    @Column(
            nullable = false
    )
    private LocalDateTime createdDate = LocalDateTime.now();

}
