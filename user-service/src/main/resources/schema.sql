DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       phone VARCHAR(20)
);

INSERT INTO users (name, email, phone) VALUES
                                           ('Juan Pérez', 'juan@example.com', '1234567890'),
                                           ('María García', 'maria@example.com', '0987654321');