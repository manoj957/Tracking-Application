CREATE EXTENSION IF NOT EXISTS "pgcrypto";

create table entity.users (
id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
first_name VARCHAR(100) NOT NULL,
last_name VARCHAR(100) NOT NULL,
email VARCHAR(255) NOT NULL UNIQUE,
password_hash VARCHAR(255) NOT NULL,
date_of_birth DATE,
active BOOLEAN NOT NULL DEFAULT true,
created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT now() NOT NULL,
modified_at TIMESTAMP WITHOUT TIME ZONE DEFAULT now() NOT NULL
)

create INDEX idx_users_email on entity.users (email);
create INDEX idx_users_name on entity.users(first_name,last_name);