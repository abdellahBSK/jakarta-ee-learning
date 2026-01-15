package com.bookstore.models;

/**
 * Represents a book in the bookstore system.
 * This model encapsulates book data with validation.
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private double price;
    private String description;
    private String imageUrl;

    /**
     * Constructs a new Book with validation.
     *
     * @param id          unique identifier
     * @param title       book title (cannot be null or empty)
     * @param author      book author (cannot be null or empty)
     * @param price       book price (must be positive)
     * @param description book description
     * @param imageUrl    URL to book image
     * @throws IllegalArgumentException if validation fails
     */
    public Book(int id, String title, String author, double price, String description, String imageUrl) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        this.id = id;
        this.title = title.trim();
        this.author = author.trim();
        this.price = price;
        this.description = description != null ? description.trim() : "";
        this.imageUrl = imageUrl != null ? imageUrl.trim() : "";
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }

    // Setters (for future updates)
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title.trim();
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
        this.author = author.trim();
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description != null ? description.trim() : "";
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl != null ? imageUrl.trim() : "";
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return id == book.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}