/*
 * Course: CSC1120
 * Spring 2024
 * Lab 14
 * Name: Kaiden Pollesch
 */

package polleschk.gui;

import polleschk.model.*;

import java.util.*;

/**
 * Class to support and hold the methods of the main class
 */
public class ListBenchmark {
    private static final int STRING_SIZE = 10;
    /**
     * Method to run the benchmark
     * @param listType the type of list
     * @param operation the operation to be performed
     * @param size size of the list
     * @param multiplier factor to increase the size of the list
     * @param numberOfTests amount of tests to run
     * @return array of times of benchmarks
     */
    public static long[] runBenchmarks(String listType, String operation, int size,
                                       int multiplier, int numberOfTests) {
        long[] times = new long[numberOfTests];
        switch (listType) {
            case "polleschk.model.OrderedList" -> {
                OrderedList list = new OrderedList(new LinkedList<>());
                int listSize = size;
                for (int i = 0; i < numberOfTests; i++) {
                    for (int j = 0; j < listSize - 1; j++) {
                        list.add(AutoCompleter.getString(STRING_SIZE));
                    }
                    String temp = AutoCompleter.getString(STRING_SIZE);
                    list.add(temp);
                    long start = System.nanoTime();
                    switch (operation) {
                        case "add" -> list.add(AutoCompleter.getString(STRING_SIZE));
                        case "exactMatch" -> list.exactMatch(temp);
                        case "allMatches" -> list.allMatches("a");
                    }
                    long time = System.nanoTime() - start;
                    listSize = listSize * multiplier;
                    times[i] = time;
                    list = new OrderedList(new LinkedList<>());
                }
            }
            case "polleschk.model.Trie" -> {
                Trie trie = new Trie();
                int listSize = size;
                for (int i = 0; i < numberOfTests; i++) {
                    for (int j = 0; j < listSize - 1; j++) {
                        trie.add(AutoCompleter.getString(STRING_SIZE));
                    }
                    String temp = AutoCompleter.getString(STRING_SIZE);
                    trie.add(temp);
                    long start = System.nanoTime();
                    switch (operation) {
                        case "add" -> trie.add(AutoCompleter.getString(STRING_SIZE));
                        case "exactMatch" -> trie.exactMatch(temp);
                        case "allMatches" -> trie.allMatches("a");
                    }
                    long time = System.nanoTime() - start;
                    listSize = listSize * multiplier;
                    times[i] = time;
                    trie = new Trie();
                }
            }
            case "polleschk.model.HashTable" -> {
                HashTable ht = new HashTable(new LinkedList<>());
                int listSize = size;
                for (int i = 0; i < numberOfTests; i++) {
                    for (int j = 0; j < listSize - 1; j++) {
                        ht.add(AutoCompleter.getString(STRING_SIZE));
                    }
                    String temp = AutoCompleter.getString(STRING_SIZE);
                    ht.add(temp);
                    long start = System.nanoTime();
                    switch (operation) {
                        case "add" -> ht.add(AutoCompleter.getString(STRING_SIZE));
                        case "exactMatch" -> ht.exactMatch(temp);
                        case "allMatches" -> ht.allMatches("a");
                    }
                    long time = System.nanoTime() - start;
                    listSize = listSize * multiplier;
                    times[i] = time;
                    ht = new HashTable(new LinkedList<>());
                }
            }
        }
        return times;
    }

    /**
     * Method to assist users
     * @return a string containing instructions for the command line
     */
    public static String getHelp() {  //Make into a string
        return """
                Command Line Arguments in Order:
                List type:
                Operation:
                Initial List Size (Integer)
                Multiplication Factor (Integer)
                Total Benchmark Runs (Integer)""";
    }

}
