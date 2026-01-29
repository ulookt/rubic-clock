package test;

import static org.junit.Assert.*;
import org.junit.Test;

public class RubikClockPureTest {

    private static final int[][][] BUTTONS = {
        { {0,0}, {0,1}, {1,0}, {1,1} }, // B1
        { {0,1}, {0,2}, {1,1}, {1,2} }, // B2
        { {1,0}, {1,1}, {2,0}, {2,1} }, // B3
        { {1,1}, {1,2}, {2,1}, {2,2} }  // B4
    };

    // Increment hour with wrap-around
    private int inc(int hour) {
        return hour % 12 + 1;
    }

    // Apply a number of presses for each button
    private int[][] applyPresses(int[][] grid, int[] presses) {
        int[][] copy = new int[3][3];
        for (int i = 0; i < 3; i++) System.arraycopy(grid[i], 0, copy[i], 0, 3);

        for (int b = 0; b < 4; b++) {
            for (int p = 0; p < presses[b]; p++) {
                for (int[] pos : BUTTONS[b]) {
                    int r = pos[0], c = pos[1];
                    copy[r][c] = inc(copy[r][c]);
                }
            }
        }
        return copy;
    }

    // Check if all clocks show 12
    private boolean isSolved(int[][] grid) {
        for (int[] row : grid)
            for (int val : row)
                if (val != 12) return false;
        return true;
    }

    // Brute-force search for solution
    private int[] solveGrid(int[][] grid) {
        for (int b1 = 0; b1 < 12; b1++)
            for (int b2 = 0; b2 < 12; b2++)
                for (int b3 = 0; b3 < 12; b3++)
                    for (int b4 = 0; b4 < 12; b4++) {
                        int[] presses = {b1, b2, b3, b4};
                        int[][] result = applyPresses(grid, presses);
                        if (isSolved(result)) return presses;
                    }
        return null; // unsolvable
    }

    private void printGrid(int[][] grid) {
        for (int[] row : grid) {
            for (int val : row) System.out.printf("%2d ", val);
            System.out.println();
        }
        System.out.println();
    }

    @Test
    public void testSolvableCase() {
        int[][] grid = {
            {12, 12, 12},
            {12, 12, 12},
            {12, 12, 12}
        };
        // Press B1 once to make a solvable puzzle
        grid[0][0] = 1; grid[0][1] = 1; grid[1][0] = 1; grid[1][1] = 1;

        System.out.println("\n--- Solvable Case ---");
        printGrid(grid);

        int[] solution = solveGrid(grid);
        assertNotNull("Solver should find a solution", solution);
        System.out.printf("Solution: B1×%d B2×%d B3×%d B4×%d%n",
                solution[0], solution[1], solution[2], solution[3]);

        // Verify solution works
        int[][] solved = applyPresses(grid, solution);
        assertTrue("Grid should be solved after applying solution", isSolved(solved));
    }

    @Test
    public void testUnsolvableCase() {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("\n--- Unsolvable Case ---");
        printGrid(grid);

        int[] solution = solveGrid(grid);
        assertNull("Solver should return null for unsolvable grid", solution);
    }
}
