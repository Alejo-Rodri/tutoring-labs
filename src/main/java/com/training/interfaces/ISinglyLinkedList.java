package com.training.interfaces;

public interface ISinglyLinkedList<T> extends Iterable<T> {
    int size();
    boolean isEmpty();
    T first();
    T last();
    void addFirst(T element);
    void addLast(T element);
    T removeFirst();
    void removeObject(T element);
    boolean contains(T value);
}
