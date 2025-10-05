DROP TABLE IF EXISTS orders;

CREATE TABLE orders (
                        id SERIAL PRIMARY KEY,
                        user_id BIGINT NOT NULL,
                        product VARCHAR(200) NOT NULL,
                        amount DECIMAL(10, 2) NOT NULL,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO orders (user_id, product, amount) VALUES
                                                  (1, 'Laptop', 1200.00),
                                                  (1, 'Mouse', 25.50),
                                                  (2, 'Teclado', 75.00);