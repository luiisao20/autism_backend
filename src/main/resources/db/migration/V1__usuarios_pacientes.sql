CREATE TABLE users (
    uuid UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE INDEX idx_users_email ON users (LOWER(email));
CREATE INDEX idx_users_status ON users (status);

CREATE TABLE patients (
    id UUID PRIMARY KEY,
    user_uuid UUID NOT NULL REFERENCES users(uuid),
    full_name VARCHAR(200) NOT NULL,
    birth_date DATE NOT NULL,
    sex VARCHAR(30),
    education VARCHAR(120),
    informant_name VARCHAR(200),
    informant_relationship VARCHAR(100),
    institution VARCHAR(200),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    deleted_at TIMESTAMPTZ
);

CREATE INDEX idx_patients_user_active ON patients (user_uuid) WHERE deleted_at IS NULL;
