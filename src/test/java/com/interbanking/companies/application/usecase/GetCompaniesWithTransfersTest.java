package com.interbanking.companies.application.usecase;

import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.domain.model.Transfer;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import com.interbanking.companies.domain.port.TransferRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetCompaniesWithTransfersTest {

    @Mock
    private CompanyRepositoryPort companyRepository;

    @Mock
    private TransferRepositoryPort transferRepository;

    private GetCompaniesWithTransfers useCase;

    @BeforeEach
    void setUp() {
        useCase = new GetCompaniesWithTransfers(companyRepository, transferRepository);
    }

    @Test
    void testReturnEmptyListWhenNoTransfersFound() {
        Pageable pageable = PageRequest.of(0, 5);
        LocalDate startOfMonth = LocalDate.now().withDayOfMonth(1);

        when(transferRepository.findByTransferDateSince(startOfMonth)).thenReturn(List.of());

        List<Company> result = useCase.execute(pageable);

        assertThat(result).isEmpty();
        verify(companyRepository, never()).findAllByIds(anySet(), any(Pageable.class));
    }

    @Test
    void testReturnCompaniesWhenTransfersExist() {
        Pageable pageable = PageRequest.of(0, 5);
        LocalDate startOfMonth = LocalDate.now().withDayOfMonth(1);

        Transfer transfer1 = Transfer.builder()
                .id(1L)
                .companyId(100L)
                .amount(BigDecimal.valueOf(5000.0))
                .dateTransfer(startOfMonth.plusDays(1))
                .build();

        Transfer transfer2 = Transfer.builder()
                .id(2L)
                .companyId(200L)
                .amount(BigDecimal.valueOf(7000.0))
                .dateTransfer(startOfMonth.plusDays(2))
                .build();

        List<Transfer> transfers = List.of(transfer1, transfer2);

        Company company1 = Company.builder()
                .id(100L)
                .cuit("20123456789")
                .businessName("Empresa A")
                .enrollmentDate(LocalDate.of(2025, 1, 10))
                .build();

        Company company2 = Company.builder()
                .id(200L)
                .cuit("20987654321")
                .businessName("Empresa B")
                .enrollmentDate(LocalDate.of(2025, 2, 15))
                .build();

        when(transferRepository.findByTransferDateSince(startOfMonth)).thenReturn(transfers);
        when(companyRepository.findAllByIds(Set.of(100L, 200L), pageable)).thenReturn(List.of(company1, company2));

        List<Company> result = useCase.execute(pageable);

        assertThat(result).hasSize(2);
        assertThat(result).extracting("businessName").containsExactlyInAnyOrder("Empresa A", "Empresa B");

        verify(transferRepository, times(1)).findByTransferDateSince(startOfMonth);
        verify(companyRepository, times(1)).findAllByIds(Set.of(100L, 200L), pageable);
    }
}
