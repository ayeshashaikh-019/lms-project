package com.hitms.lms;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Manages the library catalogue and member records.
 *
 * <p>Provides operations for adding, issuing, returning and renewing books,
 * as well as registering and looking up library members.
 */
public class LibraryService {

    /** Stores book titles and their currently available copies. */
    private final Map<String, Integer> catalogue = new LinkedHashMap<>();

    /** Stores registered member IDs and their corresponding names. */
    private final Map<Integer, String> members = new LinkedHashMap<>();

    /**
     * Creates an empty library service.
     */
    public LibraryService() {
        // The maps are initialized when the object is created.
    }

    /**
     * Registers a member under the given ID.
     *
     * @param memberId the ID to register the member under
     * @param name the name of the member
     */
    public void registerMember(int memberId, String name) {
        members.put(memberId, name);
    }

    /**
     * Looks up the name of a registered member.
     *
     * @param memberId the ID to look up
     * @return the name recorded for that ID
     * @throws MemberNotFoundException when the ID is not registered
     */
    public String findMemberById(int memberId)
            throws MemberNotFoundException {

        String name = members.get(memberId);

        if (name == null) {
            throw new MemberNotFoundException(memberId);
        }

        return name;
    }

    /**
     * Adds copies of a title or increases the copies of an existing title.
     *
     * @param title the title to add
     * @param copies the number of copies to add
     * @return the total number of available copies after adding
     * @throws IllegalArgumentException if copies is negative or title is
     * null or blank
     */
    public int addBook(String title, int copies) {

        if (copies < 0) {
            throw new IllegalArgumentException(
                    "Copies cannot be negative.");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "A title is required.");
        }

        int total = catalogue.getOrDefault(title, 0) + copies;

        catalogue.put(title, total);

        return total;
    }

    /**
     * Issues one copy of the given title and decreases available copies by one.
     *
     * @param title the title being issued
     * @return the number of available copies remaining after the issue
     * @throws BookUnavailableException if the title is not in the catalogue
     * or no copies are available
     */
    public int issueBook(String title) throws BookUnavailableException {

        int available = catalogue.getOrDefault(title, 0);

        if (available == 0) {
            throw new BookUnavailableException(
                    "No copies of '" + title + "' are available to issue.");
        }

        catalogue.put(title, available - 1);

        return available - 1;
    }

    /**
     * Calculates a new due date for a renewed loan.
     *
     * @param title the title being renewed
     * @param days the number of days to add to the current date
     * @return the calculated renewal due date
     * @throws IllegalArgumentException if days is not positive
     */
    public LocalDate renewBook(String title, int days) {

        if (days <= 0) {
            throw new IllegalArgumentException(
                    "A renewal needs at least one day.");
        }

        return LocalDate.now().plusDays(days);
    }

    /**
     * Returns one copy of a title to the library catalogue.
     *
     * @param title the title being returned
     * @return the total number of available copies after the return
     */
    public int returnBook(String title) {

        int total = catalogue.getOrDefault(title, 0) + 1;

        catalogue.put(title, total);

        return total;
    }

    /**
     * Checks whether at least one copy of a title is available.
     *
     * @param title the title to check
     * @return true if at least one copy is available, otherwise false
     */
    public boolean isAvailable(String title) {
        return catalogue.getOrDefault(title, 0) > 0;
    }

    /**
     * Calculates the total number of currently available copies
     * across all titles in the catalogue.
     *
     * @return the total number of available copies
     */
    public int outstanding() {

        int total = 0;

        for (int copies : catalogue.values()) {
            total += copies;
        }

        return total;
    }

    /**
     * Returns the number of distinct titles recorded in the catalogue.
     *
     * @return the number of distinct titles
     */
    public int titleCount() {
        return catalogue.size();
    }
}