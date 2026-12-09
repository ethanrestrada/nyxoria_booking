package com.nyxoria.company.infrastructure.adapter.out.persistence;

import com.nyxoria.company.application.model.CompanyPage;
import com.nyxoria.company.application.model.CompanySummary;
import com.nyxoria.company.application.port.out.CompanyQueryPort;
import com.nyxoria.company.domain.model.CompanyStatus;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

@Repository
public class CompanyPersistenceAdapter implements CompanyQueryPort {
    private final CompanyJpaRepository repository;

    public CompanyPersistenceAdapter(CompanyJpaRepository repository){
        this.repository = repository;
    }

    @Override
    public CompanyPage findActive(int page, int size){
        var pageable = PageRequest.of(
                page,
                size,
                Sort.by("name").ascending().and(Sort.by("id").ascending())
        );

        var result = repository.findByStatus(
                CompanyStatus.ACTIVE,
                pageable
        );

        var items = result.getContent().stream()
                .map(entity -> new CompanySummary(
                        entity.getId(),
                        entity.getSlug(),
                        entity.getName()
                ))
                .toList();

        return new CompanyPage(
                items,
                result.getNumber(),
                result.getSize(),
                result.hasNext()
        );
    }
}
