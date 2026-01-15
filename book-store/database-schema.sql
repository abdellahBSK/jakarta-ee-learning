-- Book Store Database Schema
-- Create the bookstore database if it doesn't exist
CREATE DATABASE IF NOT EXISTS bookstore CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bookstore;

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL CHECK (price >= 0),
    description TEXT,
    image_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO books (title, author, price, description, image_url) VALUES
('Clean Code', 'Robert C. Martin', 32.99, 'A handbook of agile software craftsmanship.', 'clean-code.jpg'),
('Effective Java', 'Joshua Bloch', 45.50, 'Best practices for Java programming.', 'effective-java.jpg'),
('Design Patterns', 'Gang of Four', 55.00, 'Classic book about software design.', 'design-patterns.jpg'),
('Java Concurrency in Practice', 'Brian Goetz', 42.75, 'The definitive guide to Java concurrency.', 'java-concurrency.jpg'),
('Head First Design Patterns', 'Eric Freeman', 38.25, 'A brain-friendly guide to design patterns.', 'head-first-design-patterns.jpg'),
('Spring in Action', 'Craig Walls', 48.99, 'Comprehensive guide to Spring Framework.', 'spring-in-action.jpg');

-- Create indexes for better performance
CREATE INDEX idx_books_title ON books(title);
CREATE INDEX idx_books_author ON books(author);
CREATE INDEX idx_books_price ON books(price);