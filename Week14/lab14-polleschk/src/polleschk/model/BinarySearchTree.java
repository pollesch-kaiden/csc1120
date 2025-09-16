/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.model;

import java.util.ArrayList;
import java.util.List;

/**
 * BinarySearchTree class that implements AutoCompleter
 */
public class BinarySearchTree implements AutoCompleter {
    private final List<String> items;

    /**
     * Constructs a binary search tree with empty treeSet
     * @param treeSet the inputted tree set that will build the BST
     */
    public BinarySearchTree(List<String> treeSet) {
        this.items = treeSet;
    }
    @Override
    public boolean add(String word) {
        if (word == null || word.isEmpty()) {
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
        if (prefix == null || prefix.isEmpty()) {
            return new String[0];
        }

        List<String> matches = new ArrayList<>();
        for (String item : items) {
            if (item.startsWith(prefix)) {
                matches.add(item);
            }
        }
        return matches.toArray(new String[0]);
    }

    @Override
    public void reset() {
        items.clear();
    }
}
