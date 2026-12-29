package com.hitms.lms;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject that notifies registered observers about overdue loans.
 */
public class Loan {

    private final LibraryItem item;
    private final String memberName;

    private final List<LoanObserver> observers = new ArrayList<>();

    /**
     * Creates a loan for a library member.
     *
     * @param item the borrowed library item
     * @param memberName the name of the member
     */
    public Loan(LibraryItem item, String memberName) {
        this.item = item;
        this.memberName = memberName;
    }

    /**
     * Registers an observer for overdue notifications.
     *
     * @param observer the observer to register
     */
    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /**
     * Notifies all registered observers about the overdue loan.
     */
    public void notifyOverdue() {
        for (LoanObserver observer : observers) {
            observer.onOverdue(item, memberName);
        }
    }

    /**
     * Demonstrates Singleton, Factory and Observer together.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Get the shared library database.
        LibraryDatabase db = LibraryDatabase.getInstance();

        // Create a DVD using the Factory pattern.
        LibraryItem dvd = LibraryItemFactory.createLibraryItem(
                "dvd", "The Matrix", "D-014");

        // Store the item in the shared database.
        db.records.put("D-014", dvd.toString());

        // Create a loan for a library member.
        Loan loan = new Loan(dvd, "Aisha Khan");

        // Register an observer for overdue notifications.
        loan.addObserver((item, memberName) ->
                System.out.println(
                        "[EMAIL] " + memberName
                        + ", please return '" + item
                        + "' -- it is overdue."));

        // Send overdue notification to all observers.
        loan.notifyOverdue();
    }
}