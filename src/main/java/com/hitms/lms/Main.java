package com.hitms.lms;

/**
 * Main driver for the Library Management System.
 *
 * <p>Demonstrates adding, issuing and returning books,
 * as well as sending an overdue loan notification.
 */
public class Main {

    /**
     * Runs the final LMS demonstration.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");

        // Create the library service.
        LibraryService service = new LibraryService();

        String title = "Clean Code";

        // Step 1: Add books.
        System.out.println("\n--- ADD BOOK ---");

        int available = service.addBook(title, 3);

        System.out.println(
                "Added 3 copies of " + title
                + ". Available copies: " + available);

        // Step 2: Issue a book.
        System.out.println("\n--- ISSUE BOOK ---");

        try {

            int remaining = service.issueBook(title);

            System.out.println(
                    "Issued " + title
                    + ". Available copies: " + remaining);

        } catch (BookUnavailableException problem) {

            System.out.println(problem.getMessage());
            return;
        }

        // Step 3: Return a book.
        System.out.println("\n--- RETURN BOOK ---");

        int returned = service.returnBook(title);

        System.out.println(
                "Returned " + title
                + ". Available copies: " + returned);

        // Step 4: Use the Factory to create a library item.
        System.out.println("\n--- FACTORY PATTERN ---");

        LibraryItem item = LibraryItemFactory.createLibraryItem(
                "book", title, "B-001");

        System.out.println("Created item: " + item);

        // Step 5: Use the Singleton database.
        System.out.println("\n--- SINGLETON PATTERN ---");

        LibraryDatabase database = LibraryDatabase.getInstance();

        database.records.put("B-001", item.toString());

        System.out.println("Database record: "
                + database.records.get("B-001"));

        // Step 6: Trigger an overdue notification.
        System.out.println("\n--- OBSERVER PATTERN ---");

        Loan loan = new Loan(item, "Demo Member");

        loan.addObserver((overdueItem, memberName) ->
                System.out.println(
                        "[EMAIL] " + memberName
                        + ", please return '" + overdueItem
                        + "' -- it is overdue."));

        loan.notifyOverdue();

        System.out.println("\n===== DEMONSTRATION COMPLETED =====");
    }
}