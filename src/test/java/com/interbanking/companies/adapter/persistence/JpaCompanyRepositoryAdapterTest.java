package com.interbanking.companies.adapter.persistence;

import com.interbanking.companies.adapter.persistence.entity.CompanyEntity;
import com.interbanking.companies.adapter.persistence.springdata.CompanyJpaRepository;
import com.interbanking.companies.domain.model.Company;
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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JpaCompanyRepositoryAdapterTest {

    @Mock
    private CompanyJpaRepository companyJpaRepository;

    private JpaCompanyRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new JpaCompanyRepositoryAdapter(companyJpaRepository);
    }

    @Test
    void testSaveCompany() {
        // given
        Company company = Company.builder()
                .id(1L)
                .cuit("20123456789")
                .businessName("Empresa Uno")
                .enrollmentDate(LocalDate.of(2025, 1, 10))
                .build();

        CompanyEntity entity = CompanyEntity.builder()
                .id(1L)
                .cuit("20123456789")
                .businessName("Empresa Uno")
                .enrollmentDate(LocalDate.of(2025, 1, 10))
                .build();

        when(companyJpaRepository.save(any(CompanyEntity.class))).thenReturn(entity);

        Company result = adapter.save(company);

        assertThat(result.getCuit()).isEqualTo("20123456789");
        assertThat(result.getBusinessName()).isEqualTo("Empresa Uno");

        ArgumentCaptor<CompanyEntity> captor = ArgumentCaptor.forClass(CompanyEntity.class);
        verify(companyJpaRepository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getCuit()).isEqualTo("20123456789");
    }

    @Test
    void testFindByCuit() {
        String cuit = "20987654321";
        CompanyEntity entity = CompanyEntity.builder()
                .id(2L)
                .cuit(cuit)
                .businessName("Empresa Dos")
                .enrollmentDate(LocalDate.of(2025, 2, 5))
                .build();

        when(companyJpaRepository.findByCuit(cuit)).thenReturn(Optional.of(entity));

        Optional<Company> result = adapter.findByCuit(cuit);

        assertThat(result).isPresent();
        assertThat(result.get().getBusinessName()).isEqualTo("Empresa Dos");
    }

    @Test
    void testFindEnrollmentDateGreaterThan() {
        Pageable pageable = PageRequest.of(0, 5);
        LocalDate date = LocalDate.of(2025, 1, 1);

        CompanyEntity entity = CompanyEntity.builder()
                .id(3L)
                .cuit("20333333333")
                .businessName("Empresa Tres")
                .enrollmentDate(LocalDate.of(2025, 1, 15))
                .build();

        Page<CompanyEntity> entityPage = new PageImpl<>(List.of(entity));

        when(companyJpaRepository.findByEnrollmentDateGreaterThan(date, pageable)).thenReturn(entityPage);

        Page<Company> result = adapter.findEnrollmentDateGreaterThan(date, pageable);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().getFirst().getBusinessName()).isEqualTo("Empresa Tres");
    }

    @Test
    void testFindAllByIds() {
        List<Long> ids = List.of(1L, 2L);
        CompanyEntity entity1 = CompanyEntity.builder()
                .id(1L).cuit("20111111111").businessName("Empresa Uno").enrollmentDate(LocalDate.now()).build();
        CompanyEntity entity2 = CompanyEntity.builder()
                .id(2L).cuit("20222222222").businessName("Empresa Dos").enrollmentDate(LocalDate.now()).build();

        when(companyJpaRepository.findAllById(ids)).thenReturn(List.of(entity1, entity2));

        List<Company> result = adapter.findAllByIds(ids, PageRequest.of(0, 10));

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getCuit()).isEqualTo("20111111111");
        assertThat(result.get(1).getBusinessName()).isEqualTo("Empresa Dos");
    }
}
