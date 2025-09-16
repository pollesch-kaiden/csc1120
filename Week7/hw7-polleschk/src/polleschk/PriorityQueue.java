/*
 * Course: CSC-1120
 * Homework 7
 * SJQueue Interface
 * Name: Kaiden Pollesch
 * Created: 03/01/24
 */

package polleschk;

import java.util.LinkedList;
import java.util.NoSuchElementException;
/**
 * PriorityQueue class
 * @param <E> is the class that PriorityQueue Class extends
 */
public class PriorityQueue<E extends Comparable<? super E>> implements SJQueue<E> {
    private LinkedList<E> linkedList;

    /**
     * Constructor for PriorityQueue Class
     */
    public PriorityQueue(){
        linkedList = new LinkedList<>();
    }
    @Override
    public boolean add(E e) throws NullPointerException {
        if (e == null) {
            throw new NullPointerException("A null element cannot be added to the queue");
        }
        int index = 0;
        for (E element : linkedList) {
            if (e.compareTo(element) <= 0) {
                break;
            }
            index++;
        }
        linkedList.add(index, e);
        return true;
    }

    @Override
    public boolean offer(E e) {
        if (e == null) {
            return false;
        }
        int index = 0;
        for (E element : linkedList) {
            if (e.compareTo(element) <= 0) {
                break;
            }
            index++;
        }
        linkedList.add(index, e);
        return true;
    }

    @Override
    public E remove() throws NoSuchElementException {
        return linkedList.remove();
    }

    @Override
    public E poll() {
        return linkedList.poll();
    }

    @Override
    public E element() throws NoSuchElementException {
        return linkedList.element();
    }

    @Override
    public E peek() {
        return linkedList.peek();
    }

    @Override
    public boolean isEmpty() {
        return linkedList.isEmpty();
    }

    @Override
    public Object[] toArray() {
        return linkedList.toArray();
    }
}
