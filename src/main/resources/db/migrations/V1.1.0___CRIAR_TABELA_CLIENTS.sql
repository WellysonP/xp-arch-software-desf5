CREATE TABLE desf5.clients (
	id bigserial NOT NULL,
	name varchar NOT NULL,
	email varchar NOT NULL,
	cpf varchar NOT NULL,
	phone varchar,
	adress varchar,
	status varchar NOT NULL DEFAULT 'INATIVO',
	created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp with time zone,
	CONSTRAINT clients_pk PRIMARY KEY (id),
	CONSTRAINT clients_unique UNIQUE (email),
	CONSTRAINT clients_unique_1 UNIQUE (cpf)
);