package com.interbanking.companies.domain.model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    private Long id;
    private String cuit;
    private String businessName;
    private LocalDate enrollmentDate;
}
