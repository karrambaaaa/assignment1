public class IntArray {
    private int size;
    private int[] data;

    // no-argument constructor
    public IntArray() {
        size = 0;
        data = new int[1];
    }

    // custom constructor: initializes IntArray from an int[] array
    public IntArray(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        size = array.length;
        data = new int[Math.max(1, size)];
        for (int i = 0; i < size; i++) {
            data[i] = array[i];
        }
    }

    // custom constructor: initializes IntArray from another IntArray
    // the two IntArrays become independent copies of each other
    public IntArray(IntArray array) {
        if (array == null) {
            throw new IllegalArgumentException("Input IntArray cannot be null");
        }
        size = array.size;
        data = new int[Math.max(1, array.data.length)];
        for (int i = 0; i < size; i++) {
            data[i] = array.data[i];
        }
    }

    // returns true if the IntArray is empty, otherwise returns false
    public boolean isEmpty() {
        return size == 0;
    }

    // getter for size
    public int getSize() {
        return size;
    }

    // getter for capacity
    public int getCapacity() {
        return data.length;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return;
        }
        int newCapacity = data.length == 0 ? 1 : data.length * 2;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        int[] buffer = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            buffer[i] = data[i];
        }
        data = buffer;
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // adds x at the end
    public void addLast(int x) {
        ensureCapacity(size + 1);
        data[size] = x;
        size++;
    }

    // shifts all elements to the right and adds x at the beginning
    public void addFirst(int x) {
        ensureCapacity(size + 1);
        for (int i = size; i > 0; i--) {
            data[i] = data[i - 1];
        }
        data[0] = x;
        size++;
    }

    // adds x at position i
    public void add(int i, int x) {
        checkPositionIndex(i);
        ensureCapacity(size + 1);
        for (int j = size; j > i; j--) {
            data[j] = data[j - 1];
        }
        data[i] = x;
        size++;
    }

    // returns the element at position i
    public int get(int i) {
        checkElementIndex(i);
        return data[i];
    }

    // set the element at position i to x
    public void set(int i, int x) {
        checkElementIndex(i);
        data[i] = x;
    }

    // removes and returns the first element
    public int removeFirst() {
        return remove(0);
    }

    // removes and returns the last element
    public int removeLast() {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("Cannot remove from an empty IntArray");
        }
        size--;
        return data[size];
    }

    // removes and returns the element at position i
    public int remove(int i) {
        checkElementIndex(i);
        int removed = data[i];
        for (int j = i; j < size - 1; j++) {
            data[j] = data[j + 1];
        }
        size--;
        return removed;
    }

    // returns the position of the first occurrence of x or -1 if x is not found.
    public int indexOf(int x) {
        for (int i = 0; i < size; i++) {
            if (data[i] == x) {
                return i;
            }
        }
        return -1;
    }

    // returns a copy of the IntArray
    @Override
    public IntArray clone() {
        return new IntArray(this);
    }

    // reverses the array in-place
    // e.g. [1, 2, 3] becomes [3, 2, 1]
    public void reverse() {
        int left = 0;
        int right = size - 1;
        while (left < right) {
            int temp = data[left];
            data[left] = data[right];
            data[right] = temp;
            left++;
            right--;
        }
    }

    // removes duplicates from the array in-place
    // so that [1, 2, 3, 4, 2, 1, 5, 2, 3] becomes [1, 2, 3, 4, 5]
    public void removeDuplicates() {
        int write = 0;
        for (int i = 0; i < size; i++) {
            boolean seen = false;
            for (int j = 0; j < write; j++) {
                if (data[j] == data[i]) {
                    seen = true;
                    break;
                }
            }
            if (!seen) {
                data[write] = data[i];
                write++;
            }
        }
        size = write;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");
        for (int i = 0; i < size - 1; i++) {
            s.append(data[i] + ", ");
        }
        if (size > 0) {
            s.append(data[size - 1]);
        }
        s.append("]");
        return s.toString();
    }

    // testing your class
    static void main() {
        IntArray A = new IntArray();
        System.out.println(A.isEmpty());
        System.out.println(A);
        A.addLast(7);
        A.addLast(8);
        A.addLast(6);
        System.out.println(A);
        System.out.println(A.getSize());
        System.out.println(A.getCapacity());
        System.out.println(A.isEmpty());
    }
}
