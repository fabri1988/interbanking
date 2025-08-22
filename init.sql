
CREATE TABLE companies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cuit VARCHAR(20) NOT NULL,
    business_name VARCHAR(255) NOT NULL,
    enrollment_date DATE NOT NULL
);

CREATE TABLE transfers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    company_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    debit_account VARCHAR(50),
    credit_account VARCHAR(50),
    transfer_date DATE NOT NULL,
    FOREIGN KEY (company_id) REFERENCES companies(id)
);


INSERT INTO companies (cuit, business_name, enrollment_date) VALUES
 ('20-11111111-1', 'Acme S.A.', CURRENT_DATE() - INTERVAL 10 DAY),
 ('23-22222222-2', 'Globex SRL', CURRENT_DATE() - INTERVAL 40 DAY),
 ('27-33333333-3', 'Initech', CURRENT_DATE() - INTERVAL 5 DAY);

INSERT INTO transfers (company_id, amount, debit_account, credit_account, transfer_date) VALUES
 (1, 15000.00, '001-123', '001-999', NOW() - INTERVAL 7 DAY),
 (1,  5000.50, '001-123', '001-555', NOW() - INTERVAL 1 DAY),
 (2, 40000.00, '002-777', '003-111', NOW() - INTERVAL 60 DAY),
 (3,  9000.00, '003-222', '003-888', NOW() - INTERVAL 2 DAY);