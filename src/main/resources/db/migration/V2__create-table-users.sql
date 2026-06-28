CREATE TABLE "user" (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id     UUID         NOT NULL REFERENCES tenant(id),
    name          VARCHAR(150) NOT NULL,
    email         VARCHAR(180) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role          VARCHAR(20)  NOT NULL CHECK (role IN ('ADMIN', 'SALES_REP', 'MANAGER', 'SUPER_ADMIN','EMPLOYEE')),
    active        BOOLEAN      NOT NULL DEFAULT TRUE,
    phone         VARCHAR(20),
    address       VARCHAR(255),
    avatar        VARCHAR(255),
    document_number VARCHAR(20),
    document_type VARCHAR(20) CHECK (document_type IN ('CPF', 'CNPJ', 'RG', 'CNH')),
    birth_date    DATE,
    gender        VARCHAR(20) CHECK (gender IN ('MALE', 'FEMALE', 'OTHER')),
    last_login    TIMESTAMPTZ,
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT NOW(),

    CONSTRAINT uk_user_email_tenant UNIQUE (tenant_id, email)
);

CREATE INDEX idx_user_tenant ON "user"(tenant_id);
CREATE INDEX idx_user_email ON "user"(email);