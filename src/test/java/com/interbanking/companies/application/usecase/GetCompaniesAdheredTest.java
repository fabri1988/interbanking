package com.interbanking.companies.application.usecase;

import com.interbanking.companies.domain.model.Company;
import com.interbanking.companies.domain.port.CompanyRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetCompaniesAdheredTest {

    @Mock private CompanyRepositoryPort companyRepositoryPort;

    private GetCompaniesAdhered getCompaniesAdhered;

    @BeforeEach
    void setUp() {
        getCompaniesAdhered = new GetCompaniesAdhered(companyRepositoryPort);
    }

    @Test
    void testReturnCompaniesAdheredThisMonth() {
        Pageable pageable = PageRequest.of(0, 10);
        Company company1 = new Company(1L,"20123456789", "Empresa Uno", LocalDate.now().withDayOfMonth(5));
        Company company2 = new Company(2L,"20987654321", "Empresa Dos", LocalDate.now().withDayOfMonth(10));
        Page<Company> expectedPage = new PageImpl<>(List.of(company1, company2));

        when(companyRepositoryPort.findEnrollmentDateGreaterThan(any(LocalDate.class), eq(pageable)))
                .thenReturn(expectedPage);

        Page<Company> result = getCompaniesAdhered.execute(pageable);

        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getContent().getFirst().getBusinessName()).isEqualTo("Empresa Uno");

        ArgumentCaptor<LocalDate> dateCaptor = ArgumentCaptor.forClass(LocalDate.class);
        verify(companyRepositoryPort, times(1))
                .findEnrollmentDateGreaterThan(dateCaptor.capture(), eq(pageable));

        LocalDate passedDate = dateCaptor.getValue();
        assertThat(passedDate.getDayOfMonth()).isEqualTo(1);
    }
}
