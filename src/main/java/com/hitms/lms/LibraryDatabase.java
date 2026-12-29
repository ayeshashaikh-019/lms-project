package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/**
 * A single, shared in-memory connection to the library catalogue.
 */
public class LibraryDatabase {

    private static LibraryDatabase instance;

    public final Map<String, String> records = new HashMap<>();

    /**
     * Private constructor prevents creating objects directly.
     */
    private LibraryDatabase() {
    }

    /**
     * Returns the single shared database instance.
     *
     * @return the shared LibraryDatabase object
     */
    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }

        return instance;
    }

    /**
     * Demonstrates that repeated calls return the same instance.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        LibraryDatabase db1 = LibraryDatabase.getInstance();
        LibraryDatabase db2 = LibraryDatabase.getInstance();

        db1.records.put("B-001", "Clean Code");

        System.out.println(db2.records);
        System.out.println(db1 == db2);
    }
}