/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.gui;

import polleschk.model.AutoCompleter;

/**
 * Time results for each data structure.
 */
public class ResultsTimer {
    /**
     * Measure time that it takes to do exact match operation
     * @param completer the data structure being operated on
     * @param searchTerm term being searched
     * @return time it took for operation
     */
    public static long measureExactMatchTime(AutoCompleter completer, String searchTerm) {
        if (searchTerm == null) {
            searchTerm = "";
        }
        long startTime = System.nanoTime();
        completer.exactMatch(searchTerm);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    /**
     * Measure time that it takes to do all match operation
     * @param completer the data structure being operated on
     * @param searchTerm term being searched
     * @return time it took for operation
     */
    public static long measureAllMatchTime(AutoCompleter completer, String searchTerm) {
        if (searchTerm == null) {
            searchTerm = "";
        }
        long startTime = System.nanoTime();
        completer.allMatches(searchTerm);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
}
