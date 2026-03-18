CREATE TABLE IF NOT EXISTS candidate (
    serialNumber BIGSERIAL PRIMARY KEY,
    captive VARCHAR(255) NOT NULL,
    candidate_name VARCHAR(255) NOT NULL,
    emailId VARCHAR(255) NOT NULL,
    jrss_primary VARCHAR(255) NOT NULL,
    panelist_name VARCHAR(255) NOT NULL,

    profile_received_date DATE NOT NULL,
    technical_evaluation_date DATE NOT NULL,

    progress VARCHAR(255),
    status VARCHAR(255),
    location VARCHAR(255),
    comments TEXT,
    resume BYTEA
);