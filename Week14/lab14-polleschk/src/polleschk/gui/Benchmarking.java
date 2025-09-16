package polleschk.gui;

import javafx.application.Application;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.stage.Stage;
import polleschk.model.AutoCompleter;
import polleschk.model.HashTable;
import polleschk.model.OrderedList;
import polleschk.model.Trie;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Benchmarking extends Application {
    private static final int[] SIZES = {100, 500, 1000, 5000, 10000};
    private static final int NUMBEROFTRIALS = SIZES.length;
    private static final int[] timeTakenForLL = new int[NUMBEROFTRIALS];
    private static final int[] timeTakenForTrie = new int[NUMBEROFTRIALS];
    private static final int[] timeTakenForHT = new int[NUMBEROFTRIALS];


    private static String[] generateRandomWords(int numberOfWords) {
        String[] words = new String[numberOfWords];
        for (int i = 0; i < numberOfWords; i++) {
            words[i] = getRandomWord();
        }
        return words;
    }

    private static String getRandomWord() {
        int length = (int) (Math.random() * 10) + 1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char c = (char) ('a' + Math.random() * 26);
            sb.append(c);
        }
        return sb.toString();
    }

    @Override
    public void start(Stage stage) throws Exception {

    }