/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package test;

import java.util.Arrays;

import polleschk.model.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 * This class contains JUnit tests for the AutoCompleter interface and its implementation,
 * UnorderedList. It covers all methods defined in the AutoCompleter interface and
 * verifies their functionality.
 */
public class AutoCompleterTest {

    /**
     * Test to check if the add() method is working correctly
     */
    @Test
    public void addTest() {
        AutoCompleter completerUL =
                new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completerUL.add("blueberry"));
        assertFalse(completerUL.add("apple"));
        AutoCompleter completerOL =
                new OrderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completerOL.add("blueberry"));
        assertFalse(completerOL.add("apple"));
        AutoCompleter completerBST =
                new BinarySearchTree(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completerBST.add("blueberry"));
        assertFalse(completerBST.add("apple"));
    }

    /**
     * Test to check if the size() method is working correctly
     */
    @Test
    public void sizeTest() {
        AutoCompleter completerUL =
                new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals(3, completerUL.size());
        completerUL.add("blueberry");
        assertEquals(4, completerUL.size());
        AutoCompleter completerOL =
                new OrderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals(3, completerOL.size());
        completerOL.add("blueberry");
        assertEquals(4, completerUL.size());
        AutoCompleter completerBST =
                new BinarySearchTree(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals(3, completerBST.size());
        completerBST.add("blueberry");
        assertEquals(4, completerOL.size());
    }

    /**
     * Test to check if the exactMatch() method is working correctly
     */
    @Test
    public void exactMatchTest() {
        AutoCompleter completerUnordered =
                new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completerUnordered.exactMatch("apple"));
        assertFalse(completerUnordered.exactMatch("orange"));
        assertFalse(completerUnordered.exactMatch(null));
        AutoCompleter completerOrdered =
                new OrderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completerOrdered.exactMatch("apple"));
        assertFalse(completerOrdered.exactMatch("orange"));
        assertFalse(completerOrdered.exactMatch(null));
        AutoCompleter completerBST =
                new BinarySearchTree(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completerBST.exactMatch("apple"));
        assertFalse(completerBST.exactMatch("orange"));
        assertFalse(completerBST.exactMatch(null));
    }

    /**
     * Test to check if the allMatches() method is working correctly
     */
    @Test
    public void allMatchesTest() {
        AutoCompleter completerUL =
                new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertArrayEquals(new String[] {"apple"}, completerUL.allMatches("a"));
        assertArrayEquals(new String[] {"banana"}, completerUL.allMatches("b"));
        assertArrayEquals(new String[] {"strawberry"}, completerUL.allMatches("st"));
        assertArrayEquals(new String[0], completerUL.allMatches(null));
        AutoCompleter completerOL =
                new OrderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertArrayEquals(new String[] {"apple"}, completerOL.allMatches("a"));
        assertArrayEquals(new String[] {"banana"}, completerOL.allMatches("b"));
        assertArrayEquals(new String[] {"strawberry"}, completerOL.allMatches("st"));
        assertArrayEquals(new String[0], completerOL.allMatches(null));
        AutoCompleter completerBST =
                new BinarySearchTree(Arrays.asList("apple", "banana", "strawberry"));
        assertArrayEquals(new String[] {"apple"}, completerBST.allMatches("a"));
        assertArrayEquals(new String[] {"banana"}, completerBST.allMatches("b"));
        assertArrayEquals(new String[] {"strawberry"}, completerBST.allMatches("st"));
        assertArrayEquals(new String[0], completerBST.allMatches(null));
    }

    /**
     * Test to check if the completer.getBackingClass() method is working correctly
     */
    @Test
    public void getBackingClassTest() {
        AutoCompleter completerUL =
                new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals("java.util.ArrayList", completerUL.getBackingClass());
        AutoCompleter completerOL =
                new OrderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals("java.util.ArrayList", completerOL.getBackingClass());
        AutoCompleter completerBST =
                new BinarySearchTree(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals("java.util.TreeSet", completerBST.getBackingClass());
    }

    /**
     * Test to check if the AutoCompleter.format() method is working correctly
     */
    @Test
    public void formatTest() {
        final long firstTest = 192720000000000L;
        final long secondTest = 51728000000000L;
        final long thirdTest = 2575300000000L;
        final long fourthTest = 18800000000L;
        final long fifthTest = 998800000;
        final long sixthTest = 318800;
        final long seventhTest = 7;

        assertEquals("2 day(s) 5 hour(s) 32 minute(s)",
                AutoCompleter.format(firstTest));
        assertEquals("14 hour(s) 22 minute(s) 8 second(s)",
                AutoCompleter.format(secondTest));
        assertEquals("42 minute(s) 55.3 second(s)",
                AutoCompleter.format(thirdTest));
        assertEquals("18.8 second(s)",
                AutoCompleter.format(fourthTest));
        assertEquals("998.8 millisecond(s)",
                AutoCompleter.format(fifthTest));
        assertEquals("318.8 microsecond(s)",
                AutoCompleter.format(sixthTest));
        assertEquals("7 nanosecond(s)",
                AutoCompleter.format(seventhTest));
    }

    /**
     * Test to check if the add() method is working correctly in an UnorderedList
     */
    @Test
    public void unorderedListAddTest() {
        UnorderedList completer = new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertTrue(completer.add("blueberry"));
        assertFalse(completer.add("apple"));
    }

    /**
     * Test to check if the add() method is working correctly in an UnorderedList
     */
    @Test
    public void unorderedSizeTest() {
        UnorderedList completer = new UnorderedList(Arrays.asList("apple", "banana", "strawberry"));
        assertEquals(3, completer.size());
        completer.add("blueberry");
        assertEquals(4, completer.size());
    }

    /**
     * test the add() method in the trie class
     */
    @Test
    public void testAdd() {
        Trie trie = new Trie();
        trie.add("SHE");
        trie.add("SELLS");
        trie.add("SEA");
        trie.add("SHELLS");
        trie.add("BY");

        assertTrue(trie.exactMatch("SHE"));
        assertTrue(trie.exactMatch("SELLS"));
        assertTrue(trie.exactMatch("SHELLS"));

        assertFalse(trie.exactMatch("SH"));
        assertFalse(trie.exactMatch("SHELL"));
        assertFalse(trie.exactMatch("SE"));
    }

    /**
     * test the allMatches() method in the trie class
     */

    @Test
    public void testAllMatches() {
        Trie trie = new Trie();
        trie.add("SHE");
        trie.add("SELLS");
        trie.add("SEA");
        trie.add("SHELLS");
        trie.add("BY");

        String[] matches = trie.allMatches("S");
        assertEquals(3, matches.length);
        assertTrue(Arrays.asList(matches).contains("SHE"));
        assertTrue(Arrays.asList(matches).contains("SELLS"));
        assertTrue(Arrays.asList(matches).contains("SEA"));

        matches = trie.allMatches("SH");
        assertEquals(3, matches.length);
        assertTrue(Arrays.asList(matches).contains("SHE"));
        assertTrue(Arrays.asList(matches).contains("SHELLS"));
        assertTrue(Arrays.asList(matches).contains("SH"));
    }

    /**
     * test size() method in the trie class
     */

    @Test
    public void testSize() {
        Trie trie = new Trie();
        trie.add("SHE");
        trie.add("SELLS");
        trie.add("SEA");
        trie.add("SHELLS");
        trie.add("BY");

        assertEquals(5, trie.size());
    }

    /**
     * test the getBackingClass() method in the trie class.
     */

    @Test
    public void testGetBackingClass() {
        AutoCompleter trie = new Trie();
        assertEquals("polleschk.ListMap", trie.getBackingClass());
    }
}

/*
  Discussion: What method did you find most difficult to test? Why?

  The method that I found the hardest was the format() method because everything
  had to be so precise and accurate when writing that method. As well as the decimal
  places threw me off guard. It just seemed to be the most intricate because of how
  accurate it needed to be with the text and the decimal formatting.

*/
