CREATE TABLE desf5.products (
	id bigserial NOT NULL,
	title varchar NOT NULL,
	description varchar,
	category varchar NOT NULL,
	price numeric(10, 2) NOT NULL,
	discount_percentage numeric(5, 2) DEFAULT 0,
	brand varchar,
	stock integer NOT NULL DEFAULT 0,
	sku varchar NOT NULL,
	status varchar NOT NULL DEFAULT 'ATIVO',
	created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp with time zone,
	CONSTRAINT products_pk PRIMARY KEY (id),
	CONSTRAINT products_unique_sku UNIQUE (sku)
);
