package test.model;

import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.enterprise.inject.spi.CDI;
import model.SequenceChecker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link SequenceChecker}.
 * <p>
 * This class tests the functionality of the {@code SequenceChecker} singleton bean,
 * including the methods {@code checkSequence}, {@code isArithmetic}, and {@code isGeometric}.
 * Since the tests are run outside a container that performs injection, we initialize the bean manually in the {@code @BeforeEach} method.
 * </p>
 * 
 * Note: In a container-managed test (e.g., with Arquillian), the {@code @EJB} injection would work automatically.
 * For simplicity, here we simulate the injection.
 * 
 * @author Jakub Boduch
 * @version 1.0
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ModelTest {

    // Field intended for container injection.
    @EJB
    private SequenceChecker model;

    /**
     * Initializes the model. If container injection is not available, we create an instance manually.
     */
    @BeforeEach
    void init() {
        if (model == null) {
            // Since we are not in a container, we manually instantiate the singleton.
            // Note: This is only for testing purposes. In the deployed application, the container manages the singleton.
            model = new SequenceChecker();
        }
    }

    /**
     * Converts an {@code Integer[]} array to an {@code int[]} array.
     *
     * @param array the {@code Integer[]} array to convert
     * @return the corresponding {@code int[]} array
     */
    private static int[] toPrimitive(Integer[] array) {
        return Arrays.stream(array).mapToInt(Integer::intValue).toArray();
    }

    /**
     * Provides test cases for the {@code checkSequence} method.
     *
     * @return a stream of arguments, each consisting of an {@code Integer[]} array representing a sequence and the expected result string
     */
    static Stream<Arguments> provideSequencesForCheckSequence() {
        return Stream.of(
            Arguments.of(new Integer[]{1, 3, 5, 7, 9}, "Arithmetic sequence."),
            Arguments.of(new Integer[]{2, 4, 8, 16}, "Geometric sequence."),
            Arguments.of(new Integer[]{1, 2, 4, 7}, "Neither.")
        );
    }

    /**
     * Tests the {@code checkSequence} method with valid sequences.
     *
     * @param numbersArray the {@code Integer[]} array representing the sequence to be tested
     * @param expected     the expected result string
     */
    @ParameterizedTest
    @MethodSource("provideSequencesForCheckSequence")
    void testCheckSequence(Integer[] numbersArray, String expected) {
        int[] numbers = toPrimitive(numbersArray);
        String result = model.checkSequence(numbers);
        assertEquals(expected, result);
    }

    /**
     * Provides invalid test cases for the {@code checkSequence} method.
     *
     * @return a stream of arguments, each consisting of an {@code Integer[]} array representing an invalid sequence and the expected exception message
     */
    static Stream<Arguments> provideInvalidSequences() {
        return Stream.of(
            Arguments.of(new Integer[]{1}, "The sequence must contain at least two elements.")
        );
    }

    /**
     * Tests the {@code checkSequence} method with invalid input.
     *
     * @param numbersArray    the {@code Integer[]} array representing an invalid sequence
     * @param expectedMessage the expected exception message
     */
    @ParameterizedTest
    @MethodSource("provideInvalidSequences")
    void testCheckSequenceInvalidLength(Integer[] numbersArray, String expectedMessage) {
        int[] numbers = toPrimitive(numbersArray);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> model.checkSequence(numbers));
        assertEquals(expectedMessage, exception.getMessage());
    }

    /**
     * Provides test cases for the {@code isArithmetic} method.
     *
     * @return a stream of arguments, each consisting of an {@code Integer[]} array representing a sequence and a boolean indicating if the sequence is arithmetic
     */
    static Stream<Arguments> provideSequencesForIsArithmetic() {
        return Stream.of(
            Arguments.of(new Integer[]{5, 10, 15, 20}, true),
            Arguments.of(new Integer[]{2, 4, 8, 16}, false)
        );
    }

    /**
     * Tests the {@code isArithmetic} method.
     *
     * @param numbersArray the {@code Integer[]} array representing the sequence to be tested
     * @param expected     the expected boolean result indicating if the sequence is arithmetic
     */
    @ParameterizedTest
    @MethodSource("provideSequencesForIsArithmetic")
    void testIsArithmetic(Integer[] numbersArray, boolean expected) {
        int[] numbers = toPrimitive(numbersArray);
        assertEquals(expected, model.isArithmetic(numbers));
    }

    /**
     * Provides test cases for the {@code isGeometric} method.
     *
     * @return a stream of arguments, each consisting of an {@code Integer[]} array representing a sequence and a boolean indicating if the sequence is geometric
     */
    static Stream<Arguments> provideSequencesForIsGeometric() {
        return Stream.of(
            Arguments.of(new Integer[]{3, 9, 27, 81}, true),
            Arguments.of(new Integer[]{1, 3, 5, 7}, false)
        );
    }

    /**
     * Tests the {@code isGeometric} method.
     *
     * @param numbersArray the {@code Integer[]} array representing the sequence to be tested
     * @param expected     the expected boolean result indicating if the sequence is geometric
     */
    @ParameterizedTest
    @MethodSource("provideSequencesForIsGeometric")
    void testIsGeometric(Integer[] numbersArray, boolean expected) {
        int[] numbers = toPrimitive(numbersArray);
        assertEquals(expected, model.isGeometric(numbers));
    }
}
