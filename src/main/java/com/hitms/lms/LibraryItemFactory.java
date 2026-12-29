package com.hitms.lms;

import java.util.Locale;

/**
 * Factory responsible for creating different library item objects.
 */
public class LibraryItemFactory {

    /**
     * Creates the correct LibraryItem subclass based on its type.
     *
     * @param itemType the type of library item
     * @param title the title of the item
     * @param itemId the unique item ID
     * @return the created LibraryItem object
     */
    public static LibraryItem createLibraryItem(
            String itemType, String title, String itemId) {

        if (itemType == null) {
            throw new IllegalArgumentException(
                    "Item type cannot be null.");
        }

        return switch (itemType.trim().toLowerCase(Locale.ROOT)) {
            case "book" -> new Book(title, itemId);
            case "dvd" -> new DVD(title, itemId);
            case "magazine" -> new Magazine(title, itemId);
            default -> throw new IllegalArgumentException(
                    "Unknown item type: " + itemType);
        };
    }

    /**
     * Demonstrates creating a DVD using the factory.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        LibraryItem item = createLibraryItem(
                "dvd", "The Matrix", "D-014");

        System.out.println(
                item.getClass().getSimpleName()
                + " -> " + item.getLoanPeriodDays() + " days");
    }
}