/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.model;

import java.util.*;

/**
 * Public class UnorderedList implements AutoCompleter.
 */
public class UnorderedList implements AutoCompleter {
    private final List<String> items;

    /**
     * class Constructor
     * @param items the items that will be added to a new set
     * @throws IllegalArgumentException if the list is null or contains null items
     */
    public UnorderedList(List<String> items) {
        if (items == null || items.contains(null) || items.contains("")) {
            throw new IllegalArgumentException("List may not be null, or contain null strings");
        }
        Set<String> unique = new HashSet<>(items);
        items.clear();
        items.addAll(unique);
        this.items = items;
    }
    @Override
    public boolean add(String word) {
        if (word == null || word.isEmpty()) {
            throw new IllegalArgumentException("Word cannot be null");
        }
        if (items.contains(word)) {
            return false;
        }
        return items.add(word);
    }

    @Override
    public boolean exactMatch(String target) {
        if (target == null || target.isEmpty()) {
            return false;
        }
        return items.contains(target);
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public String getBackingClass() {
        return items.getClass().getName();
    }

    @Override
    public String[] allMatches(String prefix) {
        if (prefix == null) {
            return new String[0];
        }
        return items.stream().filter(word -> word.startsWith(prefix)).toArray(String[]::new);
    }

    @Override
    public void reset() {
        items.clear();
    }

}
