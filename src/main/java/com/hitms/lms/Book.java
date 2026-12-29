package com.hitms.lms;

/**
 * Represents a book in the library.
 */
public class Book extends LibraryItem {

    /**
     * Creates a book.
     *
     * @param title the book title
     * @param itemId the book ID
     */
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the book loan period.
     *
     * @return 14 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}