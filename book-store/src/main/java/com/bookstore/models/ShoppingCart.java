package com.bookstore.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a shopping cart containing multiple cart items.
 * Manages cart operations like adding, removing, and updating items.
 */
public class ShoppingCart {
    private final List<CartItem> items;

    /**
     * Constructs an empty shopping cart.
     */
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    /**
     * Adds a book to the cart. If the book already exists, increases quantity.
     *
     * @param book     the book to add
     * @param quantity the quantity to add
     */
    public void addItem(Book book, int quantity) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        Optional<CartItem> existingItem = findItemByBookId(book.getId());
        if (existingItem.isPresent()) {
            existingItem.get().increaseQuantity(quantity);
        } else {
            items.add(new CartItem(book, quantity));
        }
    }

    /**
     * Updates the quantity of a specific book in the cart.
     *
     * @param bookId   the ID of the book to update
     * @param quantity the new quantity (if 0 or negative, removes the item)
     */
    public void updateItemQuantity(int bookId, int quantity) {
        if (quantity <= 0) {
            removeItem(bookId);
            return;
        }

        Optional<CartItem> item = findItemByBookId(bookId);
        if (item.isPresent()) {
            item.get().setQuantity(quantity);
        }
    }

    /**
     * Removes an item from the cart by book ID.
     *
     * @param bookId the ID of the book to remove
     */
    public void removeItem(int bookId) {
        items.removeIf(item -> item.getBook().getId() == bookId);
    }

    /**
     * Clears all items from the cart.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Gets all items in the cart.
     *
     * @return list of cart items
     */
    public List<CartItem> getItems() {
        return new ArrayList<>(items); // Return defensive copy
    }

    /**
     * Finds a cart item by book ID.
     *
     * @param bookId the book ID to search for
     * @return Optional containing the cart item if found
     */
    public Optional<CartItem> findItemByBookId(int bookId) {
        return items.stream()
                .filter(item -> item.getBook().getId() == bookId)
                .findFirst();
    }

    /**
     * Gets the total number of items in the cart (sum of quantities).
     *
     * @return total item count
     */
    public int getTotalItemCount() {
        return items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    /**
     * Gets the total price of all items in the cart.
     *
     * @return total price
     */
    public double getTotalPrice() {
        return items.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    /**
     * Checks if the cart is empty.
     *
     * @return true if cart has no items
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Gets the number of different items in the cart.
     *
     * @return number of unique items
     */
    public int getItemCount() {
        return items.size();
    }

    @Override
    public String toString() {
        return "ShoppingCart{" +
                "items=" + items +
                ", totalPrice=" + getTotalPrice() +
                '}';
    }
}