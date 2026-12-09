package com.nyxoria.company.application.model;

import java.util.List;

public record CompanyPage (
   List<CompanySummary> items,
   int page,
   int size,
   boolean hasNext
) {}
