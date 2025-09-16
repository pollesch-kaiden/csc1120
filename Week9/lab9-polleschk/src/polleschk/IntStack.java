/*
 * Course: CSC1120
 * Lab 9: Call Stack
 * Unit Tests
 * Kaiden Pollesch
 */
package polleschk;

import java.util.EmptyStackException;

/**
 * Public class IntStack
 */

public class IntStack {
    private Node head;

    /**
     * Pushes a new element onto the stack
     *
     * @param value the value to push onto the stack
     */
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return the number of elements in the stack.
     */
    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    /**
     * Pops off the top element off the stack
     *
     * @return the value of the element that was popped
     * @throws EmptyStackException if the stack is empty.
     */
    public int pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        int value = head.data;
        head = head.next;
        return value;
    }

    /**
     * Returns the value of the top element of the stack without removing it.
     *
     * @return the value of the top element of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return head.data;
    }

    /**
     * Checks if the stack is empty
     * @return true if the stack is empty, false otherwise.
     */
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Returns a string representation of the stack
     * @return a string representation of the stack
     */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Node current = head;
        stringBuilder.append("|          |\n");
        stringBuilder.append("|----------|\n");
        while (current != null) {
            stringBuilder.append(String.format("|%9d |\n", current.data));
            current = current.next;
        }
        stringBuilder.append("+----------+");
        return stringBuilder.toString();
    }

    private static class Node {
        private int data;
        private Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
}
