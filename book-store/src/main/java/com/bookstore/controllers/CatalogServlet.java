package com.bookstore.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.bookstore.models.Book;
import com.bookstore.services.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet handling the book catalog display.
 * Shows all available books in a grid layout.
 */
public class CatalogServlet extends HttpServlet {

    private BookService bookService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.bookService = new BookService();
    }

    /**
     * Handles GET requests to display the book catalog.
     * Retrieves all books and forwards to the catalog view.
     *
     * @param req  the HttpServletRequest
     * @param resp the HttpServletResponse
     * @throws ServletException if a servlet error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            List<Book> books = bookService.getAllBooks();
            req.setAttribute("books", books);

            req.getRequestDispatcher("/WEB-INF/views/catalog.jsp").forward(req, resp);
        } catch (Exception e) {
            // Database connection or other error - show user-friendly message
            req.setAttribute("errorMessage", "Unable to load catalog. Please check database connection and try again.");
            req.setAttribute("books", new ArrayList<Book>()); // Empty list to avoid JSP errors
            req.getRequestDispatcher("/WEB-INF/views/catalog.jsp").forward(req, resp);
        }
    }
}