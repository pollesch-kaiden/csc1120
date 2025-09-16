/*
 * Course: CSC-1120
 * Homework 7
 * SJQueue Interface
 * Name: Kaiden Pollesch
 * Created: 03/01/24
 */

package test;

import org.junit.jupiter.api.Assertions;
import polleschk.PriorityQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Incomplete Test suite for the PriorityQueue class
 */
public class PriorityQueueTests {
    private PriorityQueue<Integer> queue;
    private static final int ONE = 1;
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int FOUR = 4;
    private static final int FIVE = 5;
    private static final int SIX = 6;
    private static final int SEVEN = 7;
    private static final int EIGHT = 8;
    private static final int NINE = 9;

    /**
     * Initializes a new queue before each test
     */
    @BeforeEach
    public void setup() {
        queue = new PriorityQueue<>();
    }

    /**
     * Tests add()
     */
    @Test
    @DisplayName("Testing adding to queue")
    public void add() {
        PriorityQueue<Integer> priorityQueue = queue;

        try {
            priorityQueue.add(null);
            Assertions.fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            Assertions.assertEquals("A null element cannot be added to the queue", e.getMessage());
        }

        Assertions.assertTrue(priorityQueue.add(FIVE));
        Assertions.assertTrue(priorityQueue.offer(THREE));

        Assertions.assertTrue(priorityQueue.add(SEVEN));
        Assertions.assertTrue(priorityQueue.offer(FOUR));

        Assertions.assertTrue(priorityQueue.add(EIGHT));
        Assertions.assertTrue(priorityQueue.offer(ONE));

        Assertions.assertTrue(priorityQueue.add(FIVE));
        Assertions.assertTrue(priorityQueue.offer(FIVE));

        Assertions.assertTrue(priorityQueue.add(FOUR));
        Assertions.assertTrue(priorityQueue.offer(THREE));

        Object[] array = priorityQueue.toArray();
        Assertions.assertEquals(ONE, array[0]);
        Assertions.assertEquals(THREE, array[ONE]);
        Assertions.assertEquals(THREE, array[TWO]);
        Assertions.assertEquals(FOUR, array[THREE]);
        Assertions.assertEquals(FOUR, array[FOUR]);
        Assertions.assertEquals(FIVE, array[FIVE]);
        Assertions.assertEquals(FIVE, array[SIX]);
        Assertions.assertEquals(FIVE, array[SEVEN]);
        Assertions.assertEquals(SEVEN, array[EIGHT]);
        Assertions.assertEquals(EIGHT, array[NINE]);

    }
}
