package com.interbanking.companies.application.service;

import com.interbanking.companies.application.usecase.RegisterCompany;
import com.interbanking.companies.domain.model.Company;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CompanyCommandService {
    private final RegisterCompany registerUC;
    public Company register(String cuit, String businessName) {
        return registerUC.execute(cuit, businessName);
    }
}
