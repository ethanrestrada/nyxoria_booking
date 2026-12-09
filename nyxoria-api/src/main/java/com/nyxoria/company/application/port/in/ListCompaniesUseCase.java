package com.nyxoria.company.application.port.in;

import com.nyxoria.company.application.model.CompanyPage;

public interface ListCompaniesUseCase {

    CompanyPage execute(int page, int size);
}
