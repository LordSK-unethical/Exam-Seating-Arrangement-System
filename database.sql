-- Exam Seating Arrangement System - MySQL Script
-- Run this script to create the database and tables

-- Create database
CREATE DATABASE IF NOT EXISTS exam_seating;
USE exam_seating;

-- Drop existing tables (in reverse order due to foreign keys)
DROP TABLE IF EXISTS seating;
DROP TABLE IF EXISTS hall;
DROP TABLE IF EXISTS students;

-- Create students table
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    roll_no VARCHAR(50) NOT NULL UNIQUE
);

-- Create hall table
CREATE TABLE hall (
    id INT PRIMARY KEY AUTO_INCREMENT,
    capacity INT NOT NULL
);

-- Create seating table
CREATE TABLE seating (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    seat_no INT NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);

-- Insert sample data (optional)
-- INSERT INTO students (name, roll_no) VALUES ('John Doe', '101');
-- INSERT INTO students (name, roll_no) VALUES ('Jane Smith', '102');
-- INSERT INTO hall (capacity) VALUES (30);
