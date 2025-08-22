package com.interbanking.companies.configuration;

import com.interbanking.companies.application.service.CompanyCommandService;
import com.interbanking.companies.application.service.CompanyQueryService;
import com.interbanking.companies.application.usecase.GetCompaniesAdhered;
import com.interbanking.companies.application.usecase.GetCompaniesWithTransfers;
import com.interbanking.companies.application.usecase.RegisterCompany;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import com.interbanking.companies.domain.port.TransferRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class BeanConfiguration {


    @Bean
    public GetCompaniesWithTransfers getCompaniesWithTransfersLastDaysUseCase(
            CompanyRepositoryPort companyRepo, TransferRepositoryPort transferRepo) {
        return new GetCompaniesWithTransfers(companyRepo, transferRepo);
    }


    @Bean
    public GetCompaniesAdhered getCompaniesAdheredLastDaysUseCase(CompanyRepositoryPort companyRepo) {
        return new GetCompaniesAdhered(companyRepo);
    }


    @Bean
    public RegisterCompany registerCompanyAdhesionUseCase(CompanyRepositoryPort companyRepo) {
        return new RegisterCompany(companyRepo);
    }


    @Bean
    public CompanyQueryService companyQueryService(GetCompaniesWithTransfers transfersUC,
                                                   GetCompaniesAdhered adheredUC) {
        return new CompanyQueryService(transfersUC, adheredUC);
    }


    @Bean
    public CompanyCommandService companyCommandService(RegisterCompany registerUC) {
        return new CompanyCommandService(registerUC);
    }
}
