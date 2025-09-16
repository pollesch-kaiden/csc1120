/*
 * Course: CSC1120
 * Spring 2024
 * Lab 12
 * Name: Kaiden Pollesch
 * Created: 4/10/24
 */
package polleschk;

import java.util.List;

/**
 * Public class SmallerBiggerSort, that sorts arrays by numerical value.
 */
public class SmallerBiggerSort {
    /**
     * Used to get a feel for how the non-recursive portion of the next method works.
     * @param <T> the type of elements in the list
     * @param list the lit to rearrange
     * @param startInclusive the starting index of the sublist
     * @param endExclusive the ending index of the sublist
     * @return The method returns the index where the first element ended up being placed.
     */
    public static <T extends Comparable<T>> int smallerBigger(
            List<T> list, int startInclusive, int endExclusive) {
        T first = list.get(startInclusive);
        int smallerCount = 0;
        for (int i = startInclusive + 1; i < endExclusive; i++) {
            if (list.get(i).compareTo(first) < 0) {
                T temp = list.get(i);
                list.remove(i);
                list.add(startInclusive, temp);
                smallerCount++;
            }
        }
        return startInclusive + smallerCount;
    }

    /**
     * a recursive sort method that works by creating sublist of all the elements smaller than
     * a particular value and larger than the value (details below).
     * @param <T> the type of elements in the list
     * @param list the list to sort
     * @param startInclusive the starting index of the sublist to sort
     * @param endExclusive the ending index of the sublist to sort
     */
    public static <T extends Comparable<T>> void sort(
            List<T> list, int startInclusive, int endExclusive) {
        if (endExclusive - startInclusive <= 1){
            return;
        }
        int pivotIndex = smallerBigger(list, startInclusive, endExclusive);
        sort(list, startInclusive, pivotIndex);
        sort(list, pivotIndex + 1, endExclusive);
    }

    /**
     * calls the recursive sort() method with the bounds of the list.
     * @param <T> the type of elements in the list
     * @param list the list to sort
     */
    public static <T extends Comparable<T>> void sort(List<T> list) {
        sort(list, 0, list.size());
    }

}