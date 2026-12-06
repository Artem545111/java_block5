package practice23.queue;

public class ArrayQueueModule {
    private static final ArrayQueueADT QUEUE = new ArrayQueueADT();

    private ArrayQueueModule() {
    }

    public static void enqueue(Object value) {
        ArrayQueueADT.enqueue(QUEUE, value);
    }

    public static Object element() {
        return ArrayQueueADT.element(QUEUE);
    }

    public static Object dequeue() {
        return ArrayQueueADT.dequeue(QUEUE);
    }

    public static int size() {
        return ArrayQueueADT.size(QUEUE);
    }

    public static boolean isEmpty() {
        return ArrayQueueADT.isEmpty(QUEUE);
    }

    public static void clear() {
        ArrayQueueADT.clear(QUEUE);
    }
}
