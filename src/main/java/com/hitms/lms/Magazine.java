package com.hitms.lms;

/**
 * Represents a magazine in the library.
 */
public class Magazine extends LibraryItem {

    /**
     * Creates a magazine.
     *
     * @param title the magazine title
     * @param itemId the magazine ID
     */
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the magazine loan period.
     *
     * @return 3 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}