package com.interbanking.companies.application.usecase;

import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class RegisterCompany {
    private final CompanyRepositoryPort companyRepo;


    public Company execute(String cuit, String businessName) {
        return companyRepo.findByCuit(cuit)
                .orElseGet(() -> {
                    Company c = Company.builder()
                            .cuit(cuit)
                            .businessName(businessName)
                            .build();
                    return companyRepo.save(c);
                });
    }
}
