package com.hitms.lms;

/**
 * Common abstract parent for all library items.
 *
 * <p>Stores the shared title and ID information for different
 * types of library items.
 */
public abstract class LibraryItem {

    /** The title of the library item. */
    protected final String title;

    /** The unique identification number of the library item. */
    protected final String itemId;

    /**
     * Creates a library item with its title and ID.
     *
     * @param title the title of the item
     * @param itemId the unique ID of the item
     */
    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    /**
     * Returns the allowed borrowing period for this item type.
     *
     * @return the loan period in days
     */
    public abstract int getLoanPeriodDays();

    /**
     * Returns the item title and ID as a formatted string.
     *
     * @return the formatted item details
     */
    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}