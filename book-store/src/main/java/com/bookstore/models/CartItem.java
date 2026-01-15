package com.bookstore.models;

/**
 * Represents an item in the shopping cart.
 * Contains a book and its quantity.
 */
public class CartItem {
    private final Book book;
    private int quantity;

    /**
     * Constructs a new CartItem with the given book and quantity.
     *
     * @param book     the book to add to cart
     * @param quantity the quantity (must be positive)
     * @throws IllegalArgumentException if quantity is not positive
     */
    public CartItem(Book book, int quantity) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.book = book;
        this.quantity = quantity;
    }

    /**
     * Gets the book in this cart item.
     *
     * @return the book
     */
    public Book getBook() {
        return book;
    }

    /**
     * Gets the quantity of this item.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of this item.
     *
     * @param quantity the new quantity (must be positive)
     * @throws IllegalArgumentException if quantity is not positive
     */
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.quantity = quantity;
    }

    /**
     * Increases the quantity by the specified amount.
     *
     * @param amount the amount to add (must be positive)
     */
    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.quantity += amount;
    }

    /**
     * Calculates the total price for this cart item.
     *
     * @return the total price (book price * quantity)
     */
    public double getTotalPrice() {
        return book.getPrice() * quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CartItem cartItem = (CartItem) obj;
        return book.equals(cartItem.book);
    }

    @Override
    public int hashCode() {
        return book.hashCode();
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "book=" + book.getTitle() +
                ", quantity=" + quantity +
                ", totalPrice=" + getTotalPrice() +
                '}';
    }
}