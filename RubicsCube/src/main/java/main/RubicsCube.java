package main;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

/**
 * The {@code RubicsCube} class implements a graphical Rubik Clock game using Swing.
 * <p>
 * The game consists of a 3x3 grid of clocks, each displaying an hour between 1 and 12.
 * Four control buttons (B1–B4) increment specific 2x2 regions of clocks.
 * The player’s goal is to make all clocks show 12.
 * </p>
 * Features:
 * <ul>
 *   <li>Interactive GUI using Swing</li>
 *   <li>Manual hour editing by clicking on any clock</li>
 *   <li>Step counter with automatic restart when solved</li>
 *   <li>Menu bar with “Restart” and “Exit” options</li>
 * </ul>
 *
 * @author Ulukbek
 * @version 1.0
 */
public class RubicsCube {

    /** The main window frame. */
    private JFrame frame;

    /** Buttons representing the 3x3 clock grid. */
    private JButton[][] clockButtons;

    /** Control buttons (B1–B4). */
    private JButton[] controlButtons;

    /** Label displaying the current number of steps. */
    private JLabel stepsLabel;

    /** Number of button presses made by the player. */
    private int steps;

    /** The 3x3 grid of {@link Clock} objects. */
    private Clock[][] grid;

    /** The four {@link Button} control buttons. */
    private Button[] buttons;

    /**
     * Constructs a new {@code RubicsCube} GUI and initializes the game window.
     */
    public RubicsCube() {
        frame = new JFrame("Rubik Clock Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        initializeGame();

        // --- Center panel: 3x3 grid of clocks ---
        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        clockButtons = new JButton[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                final int row = i, col = j;
                clockButtons[i][j] = new JButton(String.valueOf(grid[i][j].getHour()));
                clockButtons[i][j].setFont(new Font("Arial", Font.BOLD, 24));
                clockButtons[i][j].setBackground(Color.WHITE);
                clockButtons[i][j].setFocusPainted(false);

                // Allow user to manually change clock hour
                clockButtons[i][j].addActionListener(e -> changeClockValue(row, col));
                gridPanel.add(clockButtons[i][j]);
            }
        }

        // --- South panel: control buttons B1–B4 ---
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        String[] names = {"B1", "B2", "B3", "B4"};
        controlButtons = new JButton[4];

        for (int i = 0; i < 4; i++) {
            controlButtons[i] = new JButton(names[i]);
            controlButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            final int index = i;
            controlButtons[i].addActionListener(e -> pressButton(index));
            buttonPanel.add(controlButtons[i]);
        }

        // --- Top panel: Step counter ---
        JPanel topPanel = new JPanel();
        stepsLabel = new JLabel("Steps: 0");
        stepsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(stepsLabel);

        // --- Menu bar setup ---
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Game");
        JMenuItem restartItem = new JMenuItem("Restart");
        JMenuItem exitItem = new JMenuItem("Exit");

        restartItem.addActionListener(e -> restartGame());
        exitItem.addActionListener(e -> System.exit(0));

        gameMenu.add(restartItem);
        gameMenu.add(exitItem);
        menuBar.add(gameMenu);
        frame.setJMenuBar(menuBar);

        // --- Add all panels to frame ---
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setResizable(false);
        frame.setVisible(true);
    }

    /**
     * Initializes the game by creating random clock values and linking them to control buttons.
     */
    private void initializeGame() {
        Random rand = new Random();
        grid = new Clock[3][3];
        buttons = new Button[4];
        steps = 0;

        // Create 9 random clocks
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = new Clock(rand.nextInt(12) + 1);
            }
        }

        // Define buttons and their affected clocks
        buttons[0] = new Button("B1", Arrays.asList(grid[0][0], grid[0][1], grid[1][0], grid[1][1]));
        buttons[1] = new Button("B2", Arrays.asList(grid[0][1], grid[0][2], grid[1][1], grid[1][2]));
        buttons[2] = new Button("B3", Arrays.asList(grid[1][0], grid[1][1], grid[2][0], grid[2][1]));
        buttons[3] = new Button("B4", Arrays.asList(grid[1][1], grid[1][2], grid[2][1], grid[2][2]));
    }

    /**
     * Handles pressing one of the control buttons.
     *
     * @param index the index of the button pressed (0–3 for B1–B4)
     */
    private void pressButton(int index) {
        buttons[index].press();
        steps++;
        stepsLabel.setText("Steps: " + steps);
        updateGrid();

        if (isSolved()) {
            JOptionPane.showMessageDialog(frame,
                    "🎉 Congratulations! You solved it in " + steps + " steps!",
                    "Victory",
                    JOptionPane.INFORMATION_MESSAGE);
            restartGame();
        }
    }

    /**
     * Prompts the player to manually change a clock’s hour via dialog.
     *
     * @param row the row index of the clock
     * @param col the column index of the clock
     */
    private void changeClockValue(int row, int col) {
        String input = JOptionPane.showInputDialog(frame,
                "Enter new hour (1–12):",
                grid[row][col].getHour());

        if (input == null) return; // User cancelled

        try {
            int newHour = Integer.parseInt(input);
            if (newHour < 1 || newHour > 12)
                throw new NumberFormatException();
            grid[row][col].setHour(newHour);
            updateGrid();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame,
                    "Please enter a valid number between 1 and 12.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Updates the clock button labels with the current grid values. */
    private void updateGrid() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                clockButtons[i][j].setText(String.valueOf(grid[i][j].getHour()));
            }
        }
    }

    /**
     * Checks whether all clocks show 12 (winning condition).
     *
     * @return {@code true} if all clocks show 12, otherwise {@code false}
     */
    private boolean isSolved() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (grid[i][j].getHour() != 12)
                    return false;
        return true;
    }

    /** Restarts the game by reinitializing the grid and resetting the step counter. */
    private void restartGame() {
        initializeGame();
        updateGrid();
        stepsLabel.setText("Steps: 0");
    }

    /**
     * Launches the Rubik Clock GUI.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(RubicsCube::new);
    }
}