CREATE TABLE clients (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(50)
);

CREATE TABLE car (
    id BIGSERIAL PRIMARY KEY,
    client_id BIGINT NOT NULL REFERENCES clients(id),
    brand VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    license_plate VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE service_tickets (
    id BIGSERIAL PRIMARY KEY,
    car_id BIGINT NOT NULL REFERENCES cars(id),
    status VARCHAR(50) NOT NULL,
    total_price NUMERIC(10, 2) NOT NULL DEFAULT 0.00
);