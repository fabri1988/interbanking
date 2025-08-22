package com.interbanking.companies.adapter.persistence.springdata;

import com.interbanking.companies.adapter.persistence.entity.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;


public interface TransferJpaRepository extends JpaRepository<TransferEntity, Long> {
    List<TransferEntity> findByTransferDateGreaterThan(LocalDate from);
}
