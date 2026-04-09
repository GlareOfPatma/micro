CREATE TABLE orders (
                        id          SERIAL PRIMARY KEY,
                        state       VARCHAR(50) NOT NULL DEFAULT 'CREATED',
                        total_price DECIMAL(19,4) NOT NULL DEFAULT 0,
                        created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE products (
                          id              SERIAL PRIMARY KEY,
                          product_name    VARCHAR(255) NOT NULL UNIQUE,
                          price           DECIMAL(19,4) NOT NULL CHECK (price >= 0),
                          count           INTEGER NOT NULL DEFAULT 0 CHECK (count >= 0),
                          created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE order_items (
                             id          SERIAL PRIMARY KEY,
                             order_id    INTEGER NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
                             product_id  INTEGER NOT NULL REFERENCES products(id) ON DELETE RESTRICT,
                             count       INTEGER NOT NULL CHECK (count > 0),
                             price       DECIMAL(19,4) NOT NULL,

                             CONSTRAINT unique_product_per_order UNIQUE (order_id, product_id)
);