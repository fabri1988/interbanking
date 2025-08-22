package com.interbanking.companies.adapter.persistence.springdata;

import com.interbanking.companies.adapter.persistence.entity.CompanyEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;


public interface CompanyJpaRepository extends JpaRepository<CompanyEntity, Long> {
    Optional<CompanyEntity> findByCuit(String cuit);

    Page<CompanyEntity> findByEnrollmentDateGreaterThan(LocalDate from, Pageable pageable);
}
