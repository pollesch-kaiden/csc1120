/*
 * Course: CSC1120
 * Spring 2024
 * Lab 7
 * Name: Kaiden Pollesch
 * Created: 2024/02/21
 */
package polleschk;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/**
 * Class to support and hold the methods of the main class
 */
public class ListBenchmark {
    /**
     * Method that will run a benchmark timing the time it takes to do an operation.
     * @param listType the type of list that we are testing
     * @param operation operation to be done on the benchmark
     * @param size the smallest list size to benchmark
     * @param multiplier the multiplicative factor used
     *                   to increase the list size for additional benchmarks.
     * @param numberOfTests the total number of benchmark runs
     * @return the time it takes to run the benchmark
     * @throws IllegalArgumentException thrown when there is no such list type
     */
    public static long[] runBenchmarks(String listType, String operation,
                                       int size, int multiplier, int numberOfTests)
            throws IllegalArgumentException {
        List<Long> times = new ArrayList<>();
        for (int i = 0; i < numberOfTests; i++) {
            long time;

            if (listType.equalsIgnoreCase("java.util.ArrayList")) {
                time = measureRunTime(new ArrayList<>(), operation, size);
            } else if (listType.equalsIgnoreCase("java.util.LinkedList")) {
                time = measureRunTime(new LinkedList<>(), operation, size);
            } else if (listType.equalsIgnoreCase("datastructures.ArrayList")) {
                time = measureRunTime(new datastructures.ArrayList<>(), operation, size);
            } else if (listType.equalsIgnoreCase("datastructures.LinkedList")) {
                time = measureRunTime(new datastructures.LinkedList<>(), operation, size);
            } else if (listType.equalsIgnoreCase("datastructures.LinkedListTurbo")) {
                time = measureRunTime(
                        new datastructures.LinkedListTurbo<>(), operation, size);
            } else {
                time = System.nanoTime();
                System.out.println(getHelp());
            }
            times.add(time);
            size = size * multiplier;
        }
        long[] result = new long[times.size()];
        for (int i = 0; i < times.size(); i++) {
            result[i] = times.get(i);
        }
        return result;
    }

    /**
     * Measures the times taken to perform a specified
     * operation on a given list with a specified size.
     * @param list the list which the operation will be performed
     * @param operation the operation to be performed on the list
     * @param size the size of the list
     * @return the time taken to perform the operation in nanoseconds
     */
    private static long measureRunTime(List<Integer> list, String operation, int size) {
        populateList(list, size);
        long startTime = System.nanoTime();
        if (operation.equalsIgnoreCase("addToFront")) {
            list.add(0, 1);
        } else if (operation.equalsIgnoreCase("indexedContains")) {
            list.contains(size - 1);
        } else if (operation.equalsIgnoreCase("contains")){
            list.contains(1);
        } else {
            System.out.println(getHelp());
        }
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    /**
     * Will populate the given list full of random numbers.
     * @param list the given list that is being populated
     * @param size size of list that is being populated
     */

    private static void populateList(List<Integer> list, int size) {
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            list.add(0, random.nextInt());
        }
    }

    /**
     * a helper method that returns a string
     * @return a string with text describing the required command line arguments.
     */
    public static String getHelp() {
        return "Command Line Arguments are as follows: " +
                "<listType> <operation> <size> <multiplier> <numberOfTests>\n " +
                "For Example: ArrayList add 1000 10 5";
    }
}