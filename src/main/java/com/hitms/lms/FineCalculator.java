package com.hitms.lms;

/**
 * Calculates library fines using named constants and extracted methods.
 */
public class FineCalculator {

    // Named constants replace unexplained numeric values.
    private static final int GRACE_PERIOD_DAYS = 5;

    private static final double FINE_PER_DAY = 0.5;

    private static final double MAX_FINE = 20.0;

    /**
     * Calculates the fine for an overdue library item.
     *
     * @param daysOverdue the number of overdue days
     * @return the calculated fine
     */
    public double calculateFine(int daysOverdue) {

        int chargeableDays = chargeableDays(daysOverdue);

        double fine = chargeableDays * FINE_PER_DAY;

        return capFine(fine);
    }

    /**
     * Calculates the number of days for which a fine is charged.
     *
     * @param daysOverdue the total overdue days
     * @return chargeable days after the grace period
     */
    private int chargeableDays(int daysOverdue) {

        return Math.max(0, daysOverdue - GRACE_PERIOD_DAYS);
    }

    /**
     * Ensures that the fine does not exceed the maximum limit.
     *
     * @param fine the calculated fine
     * @return the fine after applying the maximum limit
     */
    private double capFine(double fine) {

        return Math.min(fine, MAX_FINE);
    }
}