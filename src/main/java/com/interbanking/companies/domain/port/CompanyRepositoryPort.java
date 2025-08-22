package com.interbanking.companies.domain.port;

import com.interbanking.companies.domain.model.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface CompanyRepositoryPort {
    Company save(Company company);

    Optional<Company> findByCuit(String cuit);

    Page<Company> findEnrollmentDateGreaterThan(LocalDate fromInclusive, Pageable pageable);

    List<Company> findAllByIds(Iterable<Long> ids, Pageable pageable);
}
