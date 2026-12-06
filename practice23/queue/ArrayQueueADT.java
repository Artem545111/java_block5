package practice23.queue;

import java.util.NoSuchElementException;

public class ArrayQueueADT {
    private Object[] elements = new Object[4];
    private int head;
    private int size;

    public static void enqueue(ArrayQueueADT queue, Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Элемент очереди не может быть null");
        }
        if (queue.size == queue.elements.length) {
            Object[] expanded = new Object[queue.elements.length * 2];
            for (int i = 0; i < queue.size; i++) {
                expanded[i] = queue.elements[(queue.head + i) % queue.elements.length];
            }
            queue.elements = expanded;
            queue.head = 0;
        }
        queue.elements[(queue.head + queue.size) % queue.elements.length] = value;
        queue.size++;
    }

    public static Object element(ArrayQueueADT queue) {
        if (isEmpty(queue)) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    public static Object dequeue(ArrayQueueADT queue) {
        Object value = element(queue);
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return value;
    }

    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    public static void clear(ArrayQueueADT queue) {
        queue.elements = new Object[4];
        queue.head = 0;
        queue.size = 0;
    }
}
