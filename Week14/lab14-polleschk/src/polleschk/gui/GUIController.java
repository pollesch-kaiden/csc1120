/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import polleschk.model.*;


import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * public class that controls the GUI
 */

public class GUIController {
    @FXML
    private TextField searchWord;
    @FXML
    private ListView dictionaryListView;
    @FXML
    private TextField unSLExactQuery;
    @FXML
    private TextField unSLAllMatches;
    @FXML
    private TextField SLExactQuery;
    @FXML
    private TextField SLAllMatches;
    @FXML
    private TextField BSTExactQuery;
    @FXML
    private TextField BSTAllMatches;
    @FXML
    private TextField trieExactQuery;
    @FXML
    private TextField trieAllMatches;
    @FXML
    private TextField hashTableExactQuery;
    @FXML
    private TextField hashTableAllMatches;
    private List<String> dictionary = new ArrayList<>();
    private BinarySearchTree binarySearchTree =
            new BinarySearchTree(new ArrayList<>());
    private OrderedList orderedList = new OrderedList(new ArrayList<>());
    private UnorderedList unorderedList = new UnorderedList(new ArrayList<>());
    private Trie trie = new Trie();
    private HashTable hashTable = new HashTable(dictionary);
    /**
     * Event handling method for when dictionary button pressed
     * it opens a gui to choose a text file to search.
     */
    @FXML
    public void dictionaryChooser() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters()
                .addAll(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            dictionary = readWordsFromTXTFile(file);
            ObservableList<String> observableList = FXCollections.observableArrayList(dictionary);
            dictionaryListView.setItems(observableList);
        }
    }

    private ObservableList<String> readWordsFromTXTFile(File file) {
        ObservableList<String> words = FXCollections.observableArrayList();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    words.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.err.println("File must be readable " + e);
        }
        return words;
    }

    private void updateListView(String searchWord) {
        if (searchWord == null) {
            searchWord = "";
        }
        unorderedList = new UnorderedList(dictionary);
        orderedList = new OrderedList(dictionary);
        binarySearchTree = new BinarySearchTree(dictionary);
        trie = new Trie();
        hashTable = new HashTable(dictionary);
        for (String word : dictionary) {
            trie.add(word);
        }

        for (String word : dictionary) {
            hashTable.add(word);
        }
        List<String> matches = new ArrayList<>();
        if (!searchWord.isEmpty()) {
            matches.addAll(Arrays.asList(unorderedList.allMatches(searchWord)));
        } else {
            matches.addAll(Arrays.asList(unorderedList.allMatches("")));
        }
        ObservableList<String> itemsObservableList = FXCollections.observableArrayList(matches);
        dictionaryListView.setItems(itemsObservableList);
        if (matches.isEmpty()) {
            dictionaryListView.getItems().clear();
        }
    }

    /**
     * Event handling method for to update the dictionary
     * and the time when a button is pressed.
     */
    @FXML
    public void handleSearchAction() {
        String searchTerm = searchWord.getText();
        if (searchTerm != null && !searchTerm.isEmpty()) {
            unSLExactQuery.setText(AutoCompleter.
                    format(ResultsTimer.measureExactMatchTime(unorderedList, searchTerm)));
            unSLAllMatches.setText(AutoCompleter.
                    format(ResultsTimer.measureAllMatchTime(unorderedList, searchTerm)));
            SLExactQuery.setText(AutoCompleter.
                    format(ResultsTimer.measureExactMatchTime(orderedList, searchTerm)));
            SLAllMatches.setText(AutoCompleter.
                    format(ResultsTimer.measureAllMatchTime(orderedList, searchTerm)));
            BSTExactQuery.setText(AutoCompleter.
                    format(ResultsTimer.measureExactMatchTime(binarySearchTree, searchTerm)));
            BSTAllMatches.setText(AutoCompleter.
                    format(ResultsTimer.measureAllMatchTime(binarySearchTree, searchTerm)));
            trieExactQuery.setText(AutoCompleter.
                    format(ResultsTimer.measureExactMatchTime(trie, searchTerm)));
            trieAllMatches.setText(AutoCompleter.
                    format(ResultsTimer.measureAllMatchTime(trie, searchTerm)));
            hashTableExactQuery.setText(AutoCompleter.
                    format(ResultsTimer.measureExactMatchTime(hashTable, searchTerm)));
            hashTableAllMatches.setText(AutoCompleter.
                    format(ResultsTimer.measureAllMatchTime(hashTable, searchTerm)));
        } else {
            dictionaryListView.getItems().clear();
        }
        updateListView(searchTerm);
    }
}
