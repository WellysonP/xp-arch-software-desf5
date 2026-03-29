CREATE TABLE desf5.orders (
	id bigserial NOT NULL,
	client_id bigint NOT NULL,
	status varchar NOT NULL DEFAULT 'PENDING',
	total_amount numeric(12, 2) NOT NULL DEFAULT 0,
	created_at timestamp with time zone DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp with time zone,
	CONSTRAINT orders_pk PRIMARY KEY (id)
);

CREATE TABLE desf5.order_items (
	id bigserial NOT NULL,
	order_id bigint NOT NULL,
	product_id bigint NOT NULL,
	quantity integer NOT NULL,
	unit_price numeric(10, 2) NOT NULL,
	CONSTRAINT order_items_pk PRIMARY KEY (id),
	CONSTRAINT order_items_fk_order FOREIGN KEY (order_id) REFERENCES desf5.orders(id)
);
