package com.interbanking.companies.adapter.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "transfers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private Long companyId;


    @Column(nullable = false)
    private BigDecimal amount;


    @Column(nullable = false)
    private String debitAccount;


    @Column(nullable = false)
    private String creditAccount;


    @Column(nullable = false)
    private LocalDate transferDate;
}
