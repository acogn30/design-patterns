package com.example.practice;

/**
 * Problem:
 * Print the 9x9 multiplication table.
 *
 * Constraints:
 * - Use nested loops.
 * - Do not hardcode the output.
 * - Display the result in the format:
 *   "a x b = result".
 * - Insert a blank line between each multiplication section.
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        multiplicationTable();
    }

    private static void multiplicationTable() {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.printf("%2d x %2d = %2d%n", i ,j, (i * j));
                //System.out.println(i + " x " + j + " = " + (i * j));                
            }
            if (i != 9) System.out.println();
        }
    }
}
