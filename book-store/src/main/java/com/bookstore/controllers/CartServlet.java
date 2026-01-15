package com.bookstore.controllers;

import java.io.IOException;
import java.util.List;

import com.bookstore.models.CartItem;
import com.bookstore.models.ShoppingCart;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet handling shopping cart display and management.
 * Shows cart contents, allows quantity updates, and item removal.
 */
public class CartServlet extends HttpServlet {

    /**
     * Handles GET requests to display the shopping cart.
     * Retrieves cart from session and forwards to cart view.
     *
     * @param req  the HttpServletRequest
     * @param resp the HttpServletResponse
     * @throws ServletException if a servlet error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        ShoppingCart cart = (ShoppingCart) session.getAttribute("cart");

        if (cart == null) {
            cart = new ShoppingCart();
            session.setAttribute("cart", cart);
        }

        // Set cart data for the view
        List<CartItem> items = cart.getItems();
        req.setAttribute("cartItems", items);
        req.setAttribute("totalPrice", cart.getTotalPrice());
        req.setAttribute("itemCount", cart.getItemCount());
        req.setAttribute("totalItemCount", cart.getTotalItemCount());

        req.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(req, resp);
    }

    /**
     * Handles POST requests for cart updates (quantity changes, item removal).
     * Processes form submissions from the cart page.
     *
     * @param req  the HttpServletRequest
     * @param resp the HttpServletResponse
     * @throws ServletException if a servlet error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        ShoppingCart cart = (ShoppingCart) session.getAttribute("cart");

        if (cart == null) {
            cart = new ShoppingCart();
            session.setAttribute("cart", cart);
        }

        try {
            String action = req.getParameter("action");

            if ("update".equals(action)) {
                handleUpdateQuantity(req, cart, session);
            } else if ("remove".equals(action)) {
                handleRemoveItem(req, cart, session);
            } else if ("clear".equals(action)) {
                cart.clear();
                session.setAttribute("successMessage", "Cart cleared successfully!");
            }

            // Update cart item count in session
            session.setAttribute("cartItemCount", cart.getTotalItemCount());

        } catch (Exception e) {
            session.setAttribute("errorMessage", "An error occurred while updating the cart");
        }

        // Redirect back to cart
        resp.sendRedirect(req.getContextPath() + "/cart");
    }

    /**
     * Handles quantity update for a cart item.
     */
    private void handleUpdateQuantity(HttpServletRequest req, ShoppingCart cart, HttpSession session) {
        try {
            int bookId = Integer.parseInt(req.getParameter("bookId"));
            int quantity = Integer.parseInt(req.getParameter("quantity"));

            if (quantity <= 0) {
                cart.removeItem(bookId);
                session.setAttribute("successMessage", "Item removed from cart!");
            } else {
                cart.updateItemQuantity(bookId, quantity);
                session.setAttribute("successMessage", "Cart updated successfully!");
            }
        } catch (NumberFormatException e) {
            session.setAttribute("errorMessage", "Invalid quantity or book ID");
        }
    }

    /**
     * Handles removal of an item from the cart.
     */
    private void handleRemoveItem(HttpServletRequest req, ShoppingCart cart, HttpSession session) {
        try {
            int bookId = Integer.parseInt(req.getParameter("bookId"));
            cart.removeItem(bookId);
            session.setAttribute("successMessage", "Item removed from cart!");
        } catch (NumberFormatException e) {
            session.setAttribute("errorMessage", "Invalid book ID");
        }
    }
}