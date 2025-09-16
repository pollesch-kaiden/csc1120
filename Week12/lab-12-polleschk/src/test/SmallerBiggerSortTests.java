/*
 * Course: CSC1120
 * Spring 2024
 * Lab 12
 * Name: Kaiden Pollesch
 * Created: 4/10/24
 */
package test;

import org.junit.jupiter.api.Test;
import polleschk.SmallerBiggerSort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Public class SmallerBiggerSortTests that test the methods in the main class.
 */
public class SmallerBiggerSortTests {
    private static final int FIVE = 5;
    private static final int SIX = 6;
    private static final int EIGHT = 8;
    private static final int TWELVE = 12;
    private static final int THIRTEEN = 13;
    private static final int EIGHTEEN = 19;
    /**
     * Test to test the smaller bigger method and
     * making sure that that sorting method is working properly
     */
    @Test
    public void testSmallerBigger() {
        List<Integer> list = new ArrayList<>(Arrays.asList(
                EIGHT, 3, EIGHT, FIVE, TWELVE, 1, EIGHT, EIGHTEEN, THIRTEEN));
        int pivotIndex = SmallerBiggerSort.smallerBigger(list, 2, SIX);
        assertEquals(4, pivotIndex);
        List<Integer> expected = Arrays.asList(
                EIGHT, 3, 1, FIVE, EIGHT, TWELVE, EIGHT, EIGHTEEN, THIRTEEN);
        assertEquals(expected, list);
    }

    /**
     * Test the sort method to make sure that the sorting method is working as expected.
     */
    @Test
    public void testSort() {
        List<Integer> list = new ArrayList<>(Arrays.asList(
                EIGHT, 3, EIGHT, FIVE, TWELVE, 1, EIGHT, EIGHTEEN, THIRTEEN));
        SmallerBiggerSort.sort(list);
        List<Integer> expected = Arrays.asList(
                1, 3, FIVE, EIGHT, EIGHT, EIGHT, TWELVE, THIRTEEN, EIGHTEEN);
        assertEquals(expected, list);
    }
}
