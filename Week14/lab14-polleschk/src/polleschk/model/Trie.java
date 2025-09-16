/*
 * Course: CSC1120
 * Spring 2024
 * Lab 13
 * Name: Kaiden Pollesch
 * Created: 4/19/24
 */

package polleschk.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Trie Data Structure class implementing AutoCompleter Interface
 */
public class Trie implements AutoCompleter {
    private TrieNode root;

    /**
     * Public Trie constructor to create a new trie data structure
     */
    public Trie() {
        root = new TrieNode();
    }

    @Override
    public boolean add(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (!node.children.containsKey(c)) {
                node.children.put(c, new TrieNode());
            }
            node = node.children.get(c);
        }
        if (!node.isWord) {
            node.isWord = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean exactMatch(String target) {
        TrieNode node = root;
        for (char c : target.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return false;
            }
            node = node.children.get(c);
        }
        return node.isWord;
    }

    @Override
    public int size() {
        return size(root);
    }

    private int size(TrieNode node) {
        int size = 0;
        if (node.isWord) {
            size++;
        }
        for (TrieNode child : node.children.values()) {
            size += size(child);
        }
        return size;
    }

    @Override
    public String getBackingClass() {
        return "polleschk.ListMap";
    }

    @Override
    public String[] allMatches(String prefix) {
        List<String> matches = new ArrayList<>();
        TrieNode node = root;
        for (char c :prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return new String[0];
            }
            node = node.children.get(c);
        }
        collectWords(node, new StringBuilder(prefix), matches);
        return matches.toArray(new String[0]);
    }

    @Override
    public void reset() {

    }

    private void collectWords(TrieNode node, StringBuilder prefix, List<String> matches) {
        if (node.isWord) {
            matches.add(prefix.toString());
        }
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            prefix.append(entry.getKey());
            collectWords(entry.getValue(), prefix, matches);
            prefix.deleteCharAt(prefix.length() - 1);
        }
    }

    private static class TrieNode {
        private Map<Character, TrieNode> children;
        private boolean isWord;

        /**
         * public TrieNode method to create a new TrieNode
         */
        TrieNode() {
            children = new ListMap<>();
            isWord = false;
        }

        public Map<Character, TrieNode> getChildren() {
            return children;
        }

    }
}

