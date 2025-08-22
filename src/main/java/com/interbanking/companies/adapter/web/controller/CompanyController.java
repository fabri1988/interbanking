package com.interbanking.companies.adapter.web.controller;

import com.interbanking.companies.application.service.CompanyCommandService;
import com.interbanking.companies.application.service.CompanyQueryService;
import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.adapter.web.dto.CompanyRequest;
import com.interbanking.companies.adapter.web.dto.CompanyResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
public class CompanyController {


    private final CompanyQueryService queryService;
    private final CompanyCommandService commandService;


    @GetMapping("/transfers")
    public List<CompanyResponse> companiesWithTransfers(Pageable pageable){
        return queryService.companiesWithTransfers(pageable).stream().map(this::toResponse).toList();
    }


    @GetMapping("/adhered")
    public Page<CompanyResponse> companiesAdhered(Pageable pageable){
        Page<Company> companyPage = queryService.companiesAdhered(pageable);
        return companyPage.map(this::toResponse);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompanyResponse registerCompany(@RequestBody @Valid CompanyRequest req){
        Company c = commandService.register(req.getCuit(), req.getBusinessName());
        return toResponse(c);
    }


    private CompanyResponse toResponse(Company c){
        return CompanyResponse.builder()
                .id(c.getId())
                .cuit(c.getCuit())
                .businessName(c.getBusinessName())
                .enrollmentDate(c.getEnrollmentDate())
                .build();
    }
}
