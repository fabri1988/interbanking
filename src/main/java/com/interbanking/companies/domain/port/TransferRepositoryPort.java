package com.interbanking.companies.domain.port;

import com.interbanking.companies.domain.model.Transfer;

import java.time.LocalDate;
import java.util.List;


public interface TransferRepositoryPort {
    List<Transfer> findByTransferDateSince(LocalDate fromInclusive);
}
