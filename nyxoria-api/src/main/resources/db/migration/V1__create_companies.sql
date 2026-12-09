CREATE TABLE companies (
    id UUID PRIMARY KEY,
    slug VARCHAR(100) NOT NULL,
    name VARCHAR(200) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    default_timezone VARCHAR(100) NOT NULL DEFAULT 'America/Guatemala',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_companies_slug UNIQUE (slug),
    CONSTRAINT ck_companies_status
    CHECK (status IN ('ACTIVE', 'SUSPENDED'))
);