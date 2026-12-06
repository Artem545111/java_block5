package practice23.queue;

public class QueueTest {
    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        check(queue.size() == 2);
        check(queue.element().equals(1));
        check(queue.dequeue().equals(1));
        check(queue.element().equals(2));
        queue.clear();
        check(queue.isEmpty());

        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, 1);
        ArrayQueueADT.enqueue(adt, 2);
        check(ArrayQueueADT.size(adt) == 2);
        check(ArrayQueueADT.element(adt).equals(1));
        check(ArrayQueueADT.dequeue(adt).equals(1));
        check(ArrayQueueADT.element(adt).equals(2));
        ArrayQueueADT.clear(adt);
        check(ArrayQueueADT.isEmpty(adt));

        ArrayQueueModule.enqueue(1);
        ArrayQueueModule.enqueue(2);
        check(ArrayQueueModule.size() == 2);
        check(ArrayQueueModule.element().equals(1));
        check(ArrayQueueModule.dequeue().equals(1));
        check(ArrayQueueModule.element().equals(2));
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty());

        System.out.println("Все тесты очередей пройдены");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Тест очереди не пройден");
        }
    }
}
