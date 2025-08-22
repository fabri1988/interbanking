package com.interbanking.companies.application.usecase;

import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.domain.model.Transfer;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import com.interbanking.companies.domain.port.TransferRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@RequiredArgsConstructor
public class GetCompaniesWithTransfers {
    private final CompanyRepositoryPort companyRepo;
    private final TransferRepositoryPort transferRepo;


    public List<Company> execute(Pageable pageable) {
        LocalDate now = LocalDate.now();
        LocalDate startOfMonth = now.withDayOfMonth(1);
        List<Transfer> recent = transferRepo.findByTransferDateSince(startOfMonth);
        Set<Long> companyIds = recent.stream().map(Transfer::getCompanyId).collect(Collectors.toSet());
        if (companyIds.isEmpty()) return Collections.emptyList();
        return companyRepo.findAllByIds(companyIds, pageable);
    }
}
