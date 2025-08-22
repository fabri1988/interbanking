package com.interbanking.companies.adapter.persistence;

import com.interbanking.companies.adapter.persistence.entity.CompanyEntity;
import com.interbanking.companies.adapter.persistence.springdata.CompanyJpaRepository;
import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Component
@RequiredArgsConstructor
public class JpaCompanyRepositoryAdapter implements CompanyRepositoryPort {
    private final CompanyJpaRepository repo;

    private Company toDomain(CompanyEntity e) {
        return Company.builder()
                .id(e.getId())
                .cuit(e.getCuit())
                .businessName(e.getBusinessName())
                .enrollmentDate(e.getEnrollmentDate())
                .build();
    }

    private CompanyEntity toEntity(Company c) {
        return CompanyEntity.builder()
                .id(c.getId())
                .cuit(c.getCuit())
                .businessName(c.getBusinessName())
                .enrollmentDate(c.getEnrollmentDate())
                .build();
    }


    @Override
    public Company save(Company company) {
        CompanyEntity saved = repo.save(toEntity(company));
        return toDomain(saved);
    }


    @Override
    public Optional<Company> findByCuit(String cuit) {
        return repo.findByCuit(cuit).map(this::toDomain);
    }


    @Override
    public Page<Company> findEnrollmentDateGreaterThan(LocalDate fromInclusive, Pageable pageable) {
        Page<CompanyEntity> entityPage = repo.findByEnrollmentDateGreaterThan(fromInclusive, pageable);
        return entityPage.map(this::toDomain);

    }


    @Override
    public List<Company> findAllByIds(Iterable<Long> ids, Pageable pageable) {
        List<Company> out = new ArrayList<>();
        repo.findAllById(ids).forEach(e -> out.add(toDomain(e)));
        return out;
    }
}
