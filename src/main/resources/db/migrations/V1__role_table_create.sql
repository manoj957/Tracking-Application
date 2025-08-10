Create table entity.roles (
id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
role entity.user_role NOT NULL DEFAULT 'USER',
created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT now() NOT NULL,
modified_at TIMESTAMP WITHOUT TIME ZONE DEFAULT now() NOT NULL
)

