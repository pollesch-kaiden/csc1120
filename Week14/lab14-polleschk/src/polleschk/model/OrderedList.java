/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * OrderedList class that implements AutoCompleter
 */
public class OrderedList implements AutoCompleter {
    /**
     * Private Final list with a variable name items.
     */
    private final List<String> items;

    /**
     * class Constructor
     * @param items the items that will be added to a new set
     * @throws IllegalArgumentException if the list is null.
     */
    public OrderedList(List<String> items) throws IllegalArgumentException {
        if (items == null || items.contains(null) || items.contains("")) {
            throw new IllegalArgumentException("List may not be null, or contain null strings");
        }
        Set<String> unique = new HashSet<>(items);
        items.addAll(unique);
        this.items = items;
        Collections.sort(this.items);
        removeDuplicates();
    }
    private void removeDuplicates() {
        Iterator<String> iterator = items.iterator();
        String prev = null;
        while (iterator.hasNext()) {
            String current = iterator.next();
            if (prev != null && prev.equals(current)) {
                iterator.remove();
            }
            prev = current;
        }
    }

    @Override
    public boolean add(String word) {
        if (word == null || word.isEmpty() || items.contains(word)) {
            return false;
        }
        ListIterator<String> iterator = items.listIterator();
        boolean inserted = false;

        while (iterator.hasNext() && !inserted) {
            String nextWord = iterator.next();
            int comparison = word.compareToIgnoreCase(nextWord);
            if (comparison <= 0) {
                iterator.previous();
                iterator.add(word);
                inserted = true;
            }
        }
        return true;
    }

    @Override
    public boolean exactMatch(String target) {
        int index = Collections.binarySearch(items, target);
        return index >= 0;
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public String getBackingClass() {
        return "ArrayList (Ordered)";
    }

    @Override
    public String[] allMatches(String prefix) {
        int index = Collections.binarySearch(items, prefix);
        if (index < 0) {
            index = -index - 1;
        }
        List<String> matches = new ArrayList<>();
        while (index < items.size() && items.get(index).startsWith(prefix)) {
            matches.add(items.get(index));
            index++;
        }
        return matches.toArray(new String[0]);
    }
    public void reset() {
        items.clear();
    }
}
