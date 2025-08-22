package com.interbanking.companies.adapter.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


import java.time.LocalDate;


@Data
public class CompanyRequest {
    @NotBlank(message = "El CUIT no puede estar vacío")
    @Pattern(regexp = "^(20|23|24|27)-[0-9]{8}-[0-9]$", message = "El formato de CUIT no es válido")
    private String cuit;
    @NotBlank(message = "La razón social no puede estar vacía")
    private String businessName;
}
