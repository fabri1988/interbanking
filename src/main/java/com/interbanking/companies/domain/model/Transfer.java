package com.interbanking.companies.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transfer {
    private Long id;
    private Long companyId;
    private BigDecimal amount;
    private String debitAccount;
    private String creditAccount;
    private LocalDate dateTransfer;
}
