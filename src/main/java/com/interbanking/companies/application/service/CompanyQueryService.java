package com.interbanking.companies.application.service;

import com.interbanking.companies.application.usecase.GetCompaniesAdhered;
import com.interbanking.companies.application.usecase.GetCompaniesWithTransfers;
import com.interbanking.companies.domain.model.Company;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;


@RequiredArgsConstructor
public class CompanyQueryService {
    private final GetCompaniesWithTransfers transfersUC;
    private final GetCompaniesAdhered adheredUC;


    public List<Company> companiesWithTransfers(Pageable pageable) { return transfersUC.execute(pageable); }
    public Page<Company> companiesAdhered(Pageable pageable) { return adheredUC.execute(pageable); }
}
