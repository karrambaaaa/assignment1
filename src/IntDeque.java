public class IntDeque {
    private int size;
    private int[] array;
    private int front;

    public IntDeque() {
        size = 0;
        array = new int[1];
        front = 0;
    }

    public IntDeque(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        size = 0;
        array = new int[capacity];
        front = 0;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= array.length) {
            return;
        }
        int newCapacity = array.length * 2;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        int[] buffer = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            buffer[i] = array[(front + i) % array.length];
        }
        array = buffer;
        front = 0;
    }

    public void addFirst(int x) {
        ensureCapacity(size + 1);
        front = (front - 1 + array.length) % array.length;
        array[front] = x;
        size++;
    }

    public int peekFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return array[front];
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int removed = array[front];
        front = (front + 1) % array.length;
        size--;
        return removed;
    }

    public void addLast(int x) {
        ensureCapacity(size + 1);
        int rear = (front + size) % array.length;
        array[rear] = x;
        size++;
    }

    public int peekLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int rear = (front + size - 1) % array.length;
        return array[rear];
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int rear = (front + size - 1) % array.length;
        int removed = array[rear];
        size--;
        return removed;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[(front + i) % array.length];
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < size - 1; i++) {
            s.append(array[(front + i) % array.length]).append(", ");
        }
        if (size > 0) {
            s.append(array[(front + size - 1) % array.length]);
        }
        s.append("]");
        return s.toString();
    }
}
