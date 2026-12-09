package com.nyxoria.company.application.model;

import java.util.UUID;

public record CompanySummary (
    UUID id,
    String slug,
    String name
) {}
