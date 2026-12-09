package com.nyxoria.company.application.port.out;

import com.nyxoria.company.application.model.CompanyPage;

public interface CompanyQueryPort{
    CompanyPage findActive(int page, int size);
}
