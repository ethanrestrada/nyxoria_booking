package com.nyxoria.company.application.service;

import com.nyxoria.company.application.model.CompanyPage;
import com.nyxoria.company.application.port.in.ListCompaniesUseCase;
import com.nyxoria.company.application.port.out.CompanyQueryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ListCompaniesService implements ListCompaniesUseCase {

    private final CompanyQueryPort queryPort;

    public ListCompaniesService(CompanyQueryPort queryPort) {
        this.queryPort = queryPort;
    }

    @Override
    public CompanyPage execute(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException(
                    "La página no puede ser negativa"
            );
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "El tamaño debe estar entre 1 y 100"
            );
        }

        return queryPort.findActive(page, size);
    }
}
