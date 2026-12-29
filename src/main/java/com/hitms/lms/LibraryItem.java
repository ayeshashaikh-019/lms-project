package com.hitms.lms;

/**
 * Common abstract parent for all library items.
 */
public abstract class LibraryItem {

    protected final String title;
    protected final String itemId;

    /**
     * Creates a library item.
     *
     * @param title the item title
     * @param itemId the item ID
     */
    protected LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
    }

    /**
     * Returns the allowed loan period.
     *
     * @return loan period in days
     */
    public abstract int getLoanPeriodDays();

    @Override
    public String toString() {
        return title + " (" + itemId + ")";
    }
}