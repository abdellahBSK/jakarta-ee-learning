package com.bookstore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.bookstore.models.Book;
import com.bookstore.utils.DBConnection;

/**
 * Data Access Object for Book entities.
 * Handles all database operations related to books.
 */
public class BookRepository {

    /**
     * Retrieves all books from the database.
     *
     * @return list of all books
     * @throws RuntimeException if database operation fails
     */
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, author, price, description, image_url FROM books ORDER BY title";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Book book = mapResultSetToBook(rs);
                books.add(book);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve books from database", e);
        }

        return books;
    }

    /**
     * Finds a book by its ID.
     *
     * @param id the book ID
     * @return Optional containing the book if found, empty otherwise
     * @throws RuntimeException if database operation fails
     */
    public Optional<Book> findById(int id) {
        String sql = "SELECT id, title, author, price, description, image_url FROM books WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Book book = mapResultSetToBook(rs);
                    return Optional.of(book);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to find book with ID: " + id, e);
        }

        return Optional.empty();
    }

    /**
     * Saves a new book to the database.
     *
     * @param book the book to save (ID will be auto-generated)
     * @return the saved book with generated ID
     * @throws RuntimeException if database operation fails
     */
    public Book save(Book book) {
        String sql = "INSERT INTO books (title, author, price, description, image_url) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setDouble(3, book.getPrice());
            stmt.setString(4, book.getDescription());
            stmt.setString(5, book.getImageUrl());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating book failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    // Create a new Book instance with the generated ID
                    return new Book(generatedId, book.getTitle(), book.getAuthor(),
                                  book.getPrice(), book.getDescription(), book.getImageUrl());
                } else {
                    throw new SQLException("Creating book failed, no ID obtained.");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save book: " + book.getTitle(), e);
        }
    }

    /**
     * Updates an existing book in the database.
     *
     * @param book the book to update
     * @return the updated book
     * @throws RuntimeException if database operation fails or book not found
     */
    public Book update(Book book) {
        String sql = "UPDATE books SET title = ?, author = ?, price = ?, description = ?, image_url = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setDouble(3, book.getPrice());
            stmt.setString(4, book.getDescription());
            stmt.setString(5, book.getImageUrl());
            stmt.setInt(6, book.getId());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Updating book failed, no rows affected. Book ID: " + book.getId());
            }

            return book;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update book with ID: " + book.getId(), e);
        }
    }

    /**
     * Deletes a book from the database by ID.
     *
     * @param id the ID of the book to delete
     * @return true if the book was deleted, false if not found
     * @throws RuntimeException if database operation fails
     */
    public boolean deleteById(int id) {
        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete book with ID: " + id, e);
        }
    }

    /**
     * Searches books by title (case-insensitive partial match).
     *
     * @param query the search query
     * @return list of matching books
     * @throws RuntimeException if database operation fails
     */
    public List<Book> searchByTitle(String query) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, author, price, description, image_url FROM books WHERE LOWER(title) LIKE LOWER(?) ORDER BY title";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + query + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Book book = mapResultSetToBook(rs);
                    books.add(book);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to search books by title: " + query, e);
        }

        return books;
    }

    /**
     * Counts the total number of books in the database.
     *
     * @return the total count of books
     * @throws RuntimeException if database operation fails
     */
    public int count() {
        String sql = "SELECT COUNT(*) FROM books";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to count books", e);
        }
    }

    /**
     * Helper method to map ResultSet to Book object.
     */
    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        return new Book(
            rs.getInt("id"),
            rs.getString("title"),
            rs.getString("author"),
            rs.getDouble("price"),
            rs.getString("description"),
            rs.getString("image_url")
        );
    }
}
