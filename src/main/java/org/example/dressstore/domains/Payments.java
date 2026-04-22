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

@Entity(name = "paymentDS")
public class Payments {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dbSeq")
    @SequenceGenerator(
            name = "dbSeq",
            sequenceName = "payment_ds_seq",
            allocationSize = 1
    )
    private BigInteger id;

    @Column(
            nullable = false
    )
    private BigInteger orderId;

    @Column(
            nullable = false,
            length = 12
    )
    private BigDecimal amount;

    @Column(
            nullable = false,
            length = 30
    )
    private String method;

    @Column(
            nullable = false,
            length = 20
    )
    private String status;

    @Column(
            nullable = false
    )
    private LocalDateTime paymentDate;

}
