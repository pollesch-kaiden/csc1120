/*
 * Course: CSC1120
 * Spring 2024
 * Lab 14
 * Name: Kaiden Pollesch
 * Created: 4/30/24
 */

package polleschk.model;

import java.util.HashSet;
import java.util.List;

/**
 * public class HashTable that implements AutoCompleter
 */

public class HashTable implements AutoCompleter {
    private final HashSet<String> items;

    /**
     * Constructor for the hashTable class
     * @param items takes in a list of items
     */
    public HashTable(List<String> items) {
        this.items = new HashSet<>(items);
    }
    @Override
    public boolean add(String word) {
        return items.add(word);
    }

    @Override
    public boolean exactMatch(String target) {
        return items.contains(target);
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public String getBackingClass() {
        return "java.util.HashSet";
    }

    @Override
    public String[] allMatches(String prefix) {
        return items.stream()
                .filter(word -> word.startsWith(prefix))
                .toArray(String[]::new);
    }

    @Override
    public void reset() {
        items.clear();
    }
}
