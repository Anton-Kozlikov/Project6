DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS users;

CREATE TABLE users (id BIGSERIAL PRIMARY KEY, username VARCHAR(255) UNIQUE);

CREATE TABLE products (id BIGSERIAL PRIMARY KEY,
                       acc_num VARCHAR(255) UNIQUE,
                       balance DOUBLE PRECISION,
                       product_type VARCHAR(255),
                       user_id BIGINT REFERENCES users(id)
);

INSERT INTO users (username) VALUES('Ivanov Ivan');
INSERT INTO users (username) VALUES('Petrov Petr');
INSERT INTO users (username) VALUES('Sidorov Sidor');

INSERT INTO products (acc_num, balance, product_type, user_id)
       VALUES('40817', 5000.0, 'CARD', (SELECT id FROM users WHERE username = 'Ivanov Ivan'));

INSERT INTO products (acc_num, balance, product_type, user_id)
       VALUES('45501', 1300000.0, 'ACC', (SELECT id FROM users WHERE username = 'Petrov Petr'));

INSERT INTO products (acc_num, balance, product_type, user_id)
       VALUES('40802', 7700.0, 'ACC', (SELECT id FROM users WHERE username = 'Sidorov Sidor'));