/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk;

import java.util.TreeSet;

/**
 * BinarySearchTree class that implements AutoCompleter
 */
public class BinarySearchTree implements AutoCompleter {
    private final TreeSet<String> items;

    /**
     * Constructs a binary search tree with empty treeSet
     * @param treeSet the inputted tree set that will build the BST
     */
    public BinarySearchTree(TreeSet<String> treeSet) {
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
        if (prefix == null) {
            return new String[0];
        }
        return items.subSet(prefix, prefix + Character.MAX_VALUE).toArray(new String[0]);
    }
}
