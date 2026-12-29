package com.hitms.lms;

/**
 * Observer interface for receiving overdue loan notifications.
 */
@FunctionalInterface
public interface LoanObserver {

    /**
     * Called when a library item becomes overdue.
     *
     * @param item the overdue library item
     * @param memberName the name of the borrowing member
     */
    void onOverdue(LibraryItem item, String memberName);
}