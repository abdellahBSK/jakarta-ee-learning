package com.bookstore.dao;

import com.bookstore.models.Book;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "Clean Code", "Robert C. Martin", 32.99,
                "A handbook of agile software craftsmanship.",
                "clean-code.jpg"));

        books.add(new Book(2, "Effective Java", "Joshua Bloch", 45.50,
                "Best practices for Java programming.",
                "effective-java.jpg"));

        books.add(new Book(3, "Design Patterns", "Gang of Four", 55.00,
                "Classic book about software design.",
                "design-patterns.jpg"));

        return books;
    }
}
