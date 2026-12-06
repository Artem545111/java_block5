package practice22;

public class ArrayStack {
    private final double[] values;
    private int size;

    public ArrayStack(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Размер стека должен быть положительным");
        }
        values = new double[capacity];
    }

    public void push(double value) {
        if (size == values.length) {
            throw new IllegalStateException("Стек переполнен");
        }
        values[size++] = value;
    }

    public double pop() {
        if (size == 0) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        return values[--size];
    }

    public int size() {
        return size;
    }
}
