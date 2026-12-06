package practice23.queue;

import java.util.NoSuchElementException;

public class ArrayQueue {
    private Object[] elements = new Object[4];
    private int head;
    private int size;

    public void enqueue(Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Элемент очереди не может быть null");
        }
        if (size == elements.length) {
            Object[] expanded = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                expanded[i] = elements[(head + i) % elements.length];
            }
            elements = expanded;
            head = 0;
        }
        elements[(head + size) % elements.length] = value;
        size++;
    }

    public Object element() {
        if (isEmpty()) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return elements[head];
    }

    public Object dequeue() {
        Object value = element();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        elements = new Object[4];
        head = 0;
        size = 0;
    }
}
