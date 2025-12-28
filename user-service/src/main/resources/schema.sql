--  DROP TABLE IF EXISTS users;
--  DROP DATABASE IF EXISTS korzun_db;

CREATE DATABASE korzun_db;

CREATE TABLE IF NOT EXISTS users (
                                         user_id BIGINT PRIMARY KEY,
                                         name VARCHAR(20) NOT NULL,
                                         email VARCHAR(20) NOT NULL UNIQUE,
                                         age INT,
                                         created_at TIMESTAMP NOT NULL
);