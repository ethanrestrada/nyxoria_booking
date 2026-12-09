package com.nyxoria.company.infrastructure.adapter.out.persistence;

import com.nyxoria.company.domain.model.CompanyStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompanyJpaRepository extends JpaRepository<CompanyJpaEntity, UUID> {
    Page<CompanyJpaEntity> findByStatus(
      CompanyStatus status,
      Pageable pageable
    );
}
