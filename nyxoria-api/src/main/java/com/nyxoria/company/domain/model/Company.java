package com.nyxoria.company.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class Company {

    private final UUID id;
    private final String slug;
    private final String name;
    private CompanyStatus status;
    private final String defaultTimezone;

    public Company(UUID id, String slug, String name,
                   CompanyStatus status, String defaultTimezone) {

        this.id = Objects.requireNonNull(id, "El identificador es requerido");
        this.slug = Objects.requireNonNull(slug, "El slug es requerido");
        this.name = Objects.requireNonNull(name, "El nombre es requerido");
        this.status = Objects.requireNonNull(status, "El estado es requerido");
        this.defaultTimezone = Objects.requireNonNull(
                defaultTimezone, "La zona horaria es requerida");
    }

    public void suspend() {
        if (status == CompanyStatus.SUSPENDED) {
            throw new IllegalStateException(
                    "La empresa ya está suspendida"
            );
        }

        this.status = CompanyStatus.SUSPENDED;
    }

    public UUID getId() {
        return id;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public CompanyStatus getStatus() {
        return status;
    }

    public String getDefaultTimezone() {
        return defaultTimezone;
    }
}
