/*
 * Course: CSC-1120
 * Homework 7
 * SJQueue Interface
 * Name: Kaiden Pollesch
 * Created: 03/01/24
 */
package polleschk;

import java.util.NoSuchElementException;

/**
 * A basic Pure Queue implementation that adds Java's add, remove, element methods
 * @param <E> the type of element stored in the queue
 */
public interface SJQueue<E> {
    /**
     * Inserts the specified element into this queue if it is possible to do so immediately
     * without violating capacity restrictions, returning true upon success and throwing an
     * IllegalStateException if no space is currently available.
     *
     * @param e - the element to return
     * @return true
     * @throws NullPointerException - if the specified element is null and this queue does
     * not permit null elements
     */
    boolean add(E e) throws NullPointerException;
    /**
     * Inserts the specified element into this queue if it is possible to do so immediately
     * without violating capacity restrictions. When using a capacity-restricted queue, this
     * method is generally preferable to add(E), which can fail to insert an element only by
     * throwing an exception.
     *
     * @param e - the element to add
     * @return true if the element was added to the queue, else false
     */
    boolean offer(E e);
    /**
     * Retrieves and removes the head of this queue. This method differs from poll() only
     * in that it throws an exception if this queue is empty.
     *
     * @return the head of the queue
     * @throws NoSuchElementException - if this queue is empty
     */
    E remove() throws NoSuchElementException;
    /**
     * Retrieves and removes the head of this queue, or returns null if this queue is empty.
     *
     * @return the head of this queue, or null if this queue is empty
     */
    E poll();
    /**
     * Retrieves, but does not remove, the head of this queue. This method differs from peek
     * only in that it throws an exception if this queue is empty.
     *
     * @return the head of this queue
     * @throws NoSuchElementException - if this queue is empty
     */
    E element() throws NoSuchElementException;
    /**
     * Retrieves, but does not remove, the head of this queue, or returns null if this queue
     * is empty.
     *
     * @return the head of this queue, or null if this queue is empty
     */
    E peek();
    /**
     * Returns true if this collection contains no elements
     *
     * @return true if this collection contains no elements, else false
     */
    boolean isEmpty();
    /**
     * Returns a copy of the queue as an Object array. Use the backing data structure's
     * toArray() method and return the results.
     * @return an Object array containing all the elements of the Queue, in the order
     * they were added to the Queue
     */
    Object[] toArray();
}
