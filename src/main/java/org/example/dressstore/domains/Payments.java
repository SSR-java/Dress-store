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

@Entity(name = "paymentDS")
public class Payments {

    @Id
    private BigInteger id;

    @Column
    private BigInteger orderId;

    @Column
    private BigDecimal amount;

    @Column
    private String method;

    @Column
    private String status;

    @Column
    private LocalDateTime paymentDate;

}
