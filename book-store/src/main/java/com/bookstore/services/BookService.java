package com.bookstore.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.bookstore.dao.BookRepository;
import com.bookstore.models.Book;

/**
 * Service layer for book-related business logic.
 * Acts as an intermediary between controllers and data access layer.
 */
public class BookService {

    private final BookRepository bookRepository;

    /**
     * Constructs a new BookService with the given repository.
     *
     * @param bookRepository the data access object for books
     */
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Default constructor using the standard BookRepository.
     */
    public BookService() {
        this.bookRepository = new BookRepository();
    }

    /**
     * Retrieves all available books.
     *
     * @return list of all books
     */
    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }

    /**
     * Finds a book by its ID.
     *
     * @param id the book ID
     * @return Optional containing the book if found, empty otherwise
     */
    public Optional<Book> getBookById(int id) {
        if (id <= 0) {
            return Optional.empty();
        }
        return bookRepository.findById(id);
    }

    /**
     * Searches books by title (case-insensitive partial match).
     *
     * @param query the search query
     * @return list of matching books
     */
    public List<Book> searchBooksByTitle(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllBooks();
        }

        String trimmedQuery = query.trim();
        if (trimmedQuery.length() < 2) {
            // Require at least 2 characters for search to avoid too many results
            return new ArrayList<>();
        }

        return bookRepository.searchByTitle(trimmedQuery);
    }

    /**
     * Gets the total number of books available.
     *
     * @return the count of books
     */
    public int getBookCount() {
        return bookRepository.count();
    }

    /**
     * Adds a new book to the catalog.
     *
     * @param book the book to add (ID will be auto-generated)
     * @return the saved book with generated ID
     * @throws IllegalArgumentException if book data is invalid
     */
    public Book addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        // Validation is already done in Book constructor
        return bookRepository.save(book);
    }

    /**
     * Updates an existing book in the catalog.
     *
     * @param book the book to update
     * @return the updated book
     * @throws IllegalArgumentException if book is null or has invalid ID
     */
    public Book updateBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        if (book.getId() <= 0) {
            throw new IllegalArgumentException("Book must have a valid ID for update");
        }
        return bookRepository.update(book);
    }

    /**
     * Removes a book from the catalog by ID.
     *
     * @param id the ID of the book to remove
     * @return true if the book was removed, false if not found
     */
    public boolean removeBook(int id) {
        if (id <= 0) {
            return false;
        }
        return bookRepository.deleteById(id);
    }
}