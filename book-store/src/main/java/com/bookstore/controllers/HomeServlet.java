package com.bookstore.controllers;

import java.io.IOException;

import com.bookstore.services.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet handling the homepage of the Book Store application.
 * Displays welcome message and provides navigation to catalog.
 */
public class HomeServlet extends HttpServlet {

    private BookService bookService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.bookService = new BookService();
    }

    /**
     * Handles GET requests to display the homepage.
     * Sets up any necessary data for the homepage view.
     *
     * @param req  the HttpServletRequest
     * @param resp the HttpServletResponse
     * @throws ServletException if a servlet error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Set total book count for display on homepage
        int totalBooks = bookService.getBookCount();
        req.setAttribute("totalBooks", totalBooks);

        req.getRequestDispatcher("/WEB-INF/views/homepage.jsp").forward(req, resp);
    }
}
