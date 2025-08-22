package com.interbanking.companies.adapter.persistence;

import com.interbanking.companies.adapter.persistence.entity.TransferEntity;
import com.interbanking.companies.adapter.persistence.springdata.TransferJpaRepository;
import com.interbanking.companies.domain.model.Transfer;
import com.interbanking.companies.domain.port.TransferRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;


@Component
@RequiredArgsConstructor
public class JpaTransferRepositoryAdapter implements TransferRepositoryPort {
    private final TransferJpaRepository repo;


    private Transfer toDomain(TransferEntity e) {
        return Transfer.builder()
                .id(e.getId())
                .companyId(e.getCompanyId())
                .amount(e.getAmount())
                .debitAccount(e.getDebitAccount())
                .creditAccount(e.getCreditAccount())
                .dateTransfer(e.getTransferDate())
                .build();
    }


    @Override
    public List<Transfer> findByTransferDateSince(LocalDate fromInclusive) {
        return repo.findByTransferDateGreaterThan(fromInclusive).stream().map(this::toDomain).toList();
    }
}
