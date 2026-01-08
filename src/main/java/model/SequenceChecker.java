package model;

import jakarta.ejb.Singleton;

/**
 * Model class responsible for checking the type of a sequence.
 * <p>
 * This class provides methods to check if a given sequence of integers (provided as an {@code int[]} array)
 * is arithmetic, geometric, or neither.
 * This bean is managed as a singleton (via {@code @Singleton}), meaning only one instance is created for the entire application.
 * </p>
 * 
 * @author Jakub Boduch
 * @version 1.0
 * @since 2024-10-25
 */
@Singleton
public class SequenceChecker {

    /**
     * Checks if the sequence is arithmetic, geometric, or neither.
     *
     * @param numbers an array of integers representing the sequence
     * @return a {@code String} representing the type of the sequence: "Arithmetic sequence.", "Geometric sequence.", or "Neither."
     * @throws IllegalArgumentException if the sequence contains fewer than two elements
     */
    public String checkSequence(int[] numbers) {
        if (numbers == null || numbers.length < 2) {
            throw new IllegalArgumentException("The sequence must contain at least two elements.");
        }
        if (isArithmetic(numbers)) {
            return "Arithmetic sequence.";
        }
        if (isGeometric(numbers)) {
            return "Geometric sequence.";
        }
        return "Neither.";
    }

    /**
     * Checks if the sequence is arithmetic.
     *
     * @param numbers an array of integers representing the sequence
     * @return {@code true} if the sequence is arithmetic; {@code false} otherwise
     */
    public boolean isArithmetic(int[] numbers) {
        int diff = numbers[1] - numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] - numbers[i - 1] != diff) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if the sequence is geometric.
     *
     * @param numbers an array of integers representing the sequence
     * @return {@code true} if the sequence is geometric; {@code false} otherwise
     */
    public boolean isGeometric(int[] numbers) {
        if (numbers[0] == 0) {
            return false; // Avoid division by zero.
        }
        int ratio = numbers[1] / numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            // If any previous number is zero or the ratio doesn't match, it's not geometric.
            if (numbers[i - 1] == 0 || numbers[i] / numbers[i - 1] != ratio) {
                return false;
            }
        }
        return true;
    }
}
