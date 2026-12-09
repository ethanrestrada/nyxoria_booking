package com.nyxoria.company.infrastructure.adapter.in.graphql;

import com.nyxoria.company.application.model.CompanyPage;
import com.nyxoria.company.application.port.in.ListCompaniesUseCase;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CompanyGraphQlController {
    private final ListCompaniesUseCase useCase;

    public CompanyGraphQlController(ListCompaniesUseCase useCase) {
        this.useCase = useCase;
    }

    @QueryMapping
    public CompanyPage companies(
            @Argument int page,
            @Argument int size
    ){
        return useCase.execute(page, size);
    }
}
