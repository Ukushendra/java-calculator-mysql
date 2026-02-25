show databases;
use calculator_db;
CREATE TABLE history (
    id INT PRIMARY KEY AUTO_INCREMENT,
    num1 DOUBLE,
    operator VARCHAR(5),
    num2 DOUBLE,
    result DOUBLE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
select * from history;