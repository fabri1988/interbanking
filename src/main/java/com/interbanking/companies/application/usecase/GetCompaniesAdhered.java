package com.interbanking.companies.application.usecase;

import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.time.LocalDate;


@RequiredArgsConstructor
public class GetCompaniesAdhered {
    private final CompanyRepositoryPort companyRepo;


    public Page<Company> execute(Pageable pageable) {
        LocalDate now = LocalDate.now();
        LocalDate startOfMonth = now.withDayOfMonth(1);
        return companyRepo.findEnrollmentDateGreaterThan(startOfMonth, pageable);
    }
}
