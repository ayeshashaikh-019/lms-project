package com.hitms.lms;

/**
 * Represents a DVD in the library.
 */
public class DVD extends LibraryItem {

    /**
     * Creates a DVD.
     *
     * @param title the DVD title
     * @param itemId the DVD ID
     */
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the DVD loan period.
     *
     * @return 7 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}