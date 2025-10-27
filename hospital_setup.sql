CREATE DATABASE IF NOT EXISTS hospital_queue_db;
USE hospital_queue_db;

CREATE TABLE IF NOT EXISTS departments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    abbreviation VARCHAR(10) NOT NULL
);

INSERT IGNORE INTO departments (name, abbreviation) VALUES
('ENT', 'ENT'),
('Pediatrics', 'PED'),
('General Medicine', 'GEN');

CREATE TABLE IF NOT EXISTS patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    token VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(200) NOT NULL,
    department VARCHAR(100) NOT NULL,
    status ENUM('waiting', 'served') DEFAULT 'waiting',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    served_at TIMESTAMP NULL
);

CREATE INDEX IF NOT EXISTS idx_dept_status ON patients(department, status);
CREATE INDEX IF NOT EXISTS idx_token ON patients(token);
CREATE INDEX IF NOT EXISTS idx_created_at ON patients(created_at);

CREATE OR REPLACE VIEW waiting_patients AS
SELECT id, token, name, department, status, created_at, served_at
FROM patients
WHERE status = 'waiting'
ORDER BY department, created_at ASC;
