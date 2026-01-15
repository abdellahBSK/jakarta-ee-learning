package com.bookstore.controllers;

import java.io.IOException;
import java.util.Optional;

import com.bookstore.models.Book;
import com.bookstore.models.ShoppingCart;
import com.bookstore.services.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet handling adding items to the shopping cart.
 * Processes POST requests to add books to the session-based cart.
 */
public class AddToCartServlet extends HttpServlet {

    private BookService bookService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.bookService = new BookService();
    }

    /**
     * Handles POST requests to add items to the cart.
     * Validates input, adds book to cart, and redirects with feedback.
     *
     * @param req  the HttpServletRequest
     * @param resp the HttpServletResponse
     * @throws ServletException if a servlet error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            // Get book ID from request
            String bookIdParam = req.getParameter("bookId");
            if (bookIdParam == null || bookIdParam.trim().isEmpty()) {
                setErrorMessage(req, resp, "Invalid book ID");
                return;
            }

            int bookId;
            try {
                bookId = Integer.parseInt(bookIdParam.trim());
            } catch (NumberFormatException e) {
                setErrorMessage(req, resp, "Invalid book ID format");
                return;
            }

            // Find the book
            Optional<Book> bookOpt = bookService.getBookById(bookId);
            if (bookOpt.isEmpty()) {
                setErrorMessage(req, resp, "Book not found");
                return;
            }

            Book book = bookOpt.get();

            // Get or create shopping cart from session
            HttpSession session = req.getSession();
            ShoppingCart cart = (ShoppingCart) session.getAttribute("cart");
            if (cart == null) {
                cart = new ShoppingCart();
                session.setAttribute("cart", cart);
            }

            // Add book to cart (default quantity 1)
            cart.addItem(book, 1);

            // Set success message
            session.setAttribute("successMessage", "\"" + book.getTitle() + "\" added to cart!");
            session.setAttribute("cartItemCount", cart.getTotalItemCount());

            // Redirect back to catalog
            resp.sendRedirect(req.getContextPath() + "/catalog");

        } catch (Exception e) {
            // Log error and redirect with error message
            setErrorMessage(req, resp, "An error occurred while adding item to cart");
        }
    }

    /**
     * Helper method to set error message and redirect.
     */
    private void setErrorMessage(HttpServletRequest req, HttpServletResponse resp, String message)
            throws IOException {
        HttpSession session = req.getSession();
        session.setAttribute("errorMessage", message);
        resp.sendRedirect(req.getContextPath() + "/catalog");
    }
}