package com.interbanking.companies.adapter.web.dto;

import lombok.Builder; import lombok.Data;
import java.time.LocalDate;


@Data @Builder
public class CompanyResponse {
    private Long id;
    private String cuit;
    private String businessName;
    private LocalDate enrollmentDate;
}
