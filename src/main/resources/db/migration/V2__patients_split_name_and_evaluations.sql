ALTER TABLE patients
    ADD COLUMN first_name VARCHAR(120),
    ADD COLUMN last_name VARCHAR(120);

UPDATE patients
SET
    first_name = COALESCE(NULLIF(SPLIT_PART(TRIM(full_name), ' ', 1), ''), 'Sin nombre'),
    last_name = COALESCE(NULLIF(TRIM(SUBSTRING(TRIM(full_name) FROM POSITION(' ' IN TRIM(full_name)) + 1)), ''), 'Sin apellido')
WHERE first_name IS NULL OR last_name IS NULL;

ALTER TABLE patients
    ALTER COLUMN first_name SET NOT NULL,
    ALTER COLUMN last_name SET NOT NULL;

CREATE TABLE evaluations (
    id UUID PRIMARY KEY,
    user_uuid UUID NOT NULL REFERENCES users(uuid),
    patient_id UUID NOT NULL REFERENCES patients(id),
    prueba_id VARCHAR(80) NOT NULL,
    prueba_version INT NOT NULL DEFAULT 1,
    prueba_short_name VARCHAR(80),
    prueba_title VARCHAR(255),
    age_years INT NOT NULL,
    age_months INT NOT NULL,
    context_json JSONB,
    answers_json JSONB NOT NULL,
    result_summary_json JSONB,
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    deleted_at TIMESTAMPTZ
);

CREATE INDEX idx_evaluations_user_active ON evaluations (user_uuid, created_at DESC) WHERE deleted_at IS NULL;
CREATE INDEX idx_evaluations_patient_active ON evaluations (patient_id, created_at DESC) WHERE deleted_at IS NULL;
