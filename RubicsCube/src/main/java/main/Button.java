package main;

import java.util.List;

/**
 * Represents one of the four control buttons (B1–B4) in the Rubik Clock game.
 * <p>
 * Each button affects a group of four clocks. When pressed, it increments each
 * affected clock’s hour by one.
 * </p>
 */
public class Button {
    /** The clocks affected when this button is pressed. */
    private final List<Clock> affectedClocks;

    /** The button’s name (e.g., "B1", "B2"). */
    private final String name;

    /**
     * Constructs a {@code Button} with a name and associated clocks.
     *
     * @param name the name of the button (e.g., "B1")
     * @param affectedClocks the clocks affected by this button
     */
    public Button(String name, List<Clock> affectedClocks) {
        this.name = name;
        this.affectedClocks = affectedClocks;
    }

    /** Increments all affected clocks by one hour. */
    public void press() {
        for (Clock clock : affectedClocks) {
            clock.increment();
        }
    }

    /**
     * Returns the name of this button.
     *
     * @return the button name (e.g., "B1")
     */
    public String getName() {
        return name;
    }
}