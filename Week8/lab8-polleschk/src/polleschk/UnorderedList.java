/*
 * Course: CSC1120
 * Spring 2024
 * Lab 8
 * Name: Kaiden Pollesch
 * Created: 3/19/24
 */
package polleschk;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Public class UnorderedList implements AutoCompleter.
 */
public class UnorderedList implements AutoCompleter {
    private final List<String> items;

    /**
     * class Constructor
     * @param items the items that will be added to a new set
     */
    public UnorderedList(List<String> items) {
        Set<String> unique = new HashSet<>(items);
        this.items = items;
        this.items.clear();
        this.items.addAll(unique);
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
}
