package main;

/**
 * Represents a single clock in the Rubik Clock game.
 * <p>
 * Each clock can display an hour between 1 and 12. The clock can be incremented
 * by one hour, and wraps back to 1 after 12.
 * </p>
 */
public class Clock {
    /** The current hour (1–12). */
    private int hour;

    /**
     * Constructs a {@code Clock} with the specified hour.
     *
     * @param hour initial hour (must be between 1 and 12)
     * @throws IllegalArgumentException if the hour is out of range
     */
    public Clock(int hour) {
        setHour(hour);
    }

    /** Increments the clock’s hour by one, wrapping to 1 after 12. */
    public void increment() {
        hour = (hour % 12) + 1;
    }

    /**
     * Returns the current hour of this clock.
     *
     * @return the hour (1–12)
     */
    public int getHour() {
        return hour;
    }

    /**
     * Sets the clock’s hour.
     *
     * @param hour the new hour (must be between 1 and 12)
     * @throws IllegalArgumentException if the hour is out of range
     */
    public void setHour(int hour) {
        if (hour < 1 || hour > 12) {
            throw new IllegalArgumentException("Hour must be between 1 and 12");
        }
        this.hour = hour;
    }

    /**
     * Returns a string representation of the clock’s current hour.
     *
     * @return the hour as a string
     */
    @Override
    public String toString() {
        return String.valueOf(hour);
    }
}