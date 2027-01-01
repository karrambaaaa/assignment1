public class IntSet {
    private int size;
    private int[] array;

    public IntSet() {
        size = 0;
        array = new int[1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private int binarySearch(int x) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == x) {
                return mid;
            } else if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -(left) - 1;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= array.length) {
            return;
        }
        int newCapacity = array.length == 0 ? 1 : array.length * 2;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        int[] buffer = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            buffer[i] = array[i];
        }
        array = buffer;
    }

    private void appendSorted(int x) {
        ensureCapacity(size + 1);
        array[size] = x;
        size++;
    }

    public void add(int x) {
        int idx = binarySearch(x);
        if (idx >= 0) {
            return;
        }
        int insertPos = -(idx + 1);
        ensureCapacity(size + 1);
        for (int i = size; i > insertPos; i--) {
            array[i] = array[i - 1];
        }
        array[insertPos] = x;
        size++;
    }

    public void remove(int x) {
        int idx = binarySearch(x);
        if (idx < 0) {
            return;
        }
        for (int i = idx; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }

    public boolean contains(int x) {
        return binarySearch(x) >= 0;
    }

    public boolean isSubsetOf(IntSet that) {
        if (that == null || this.size > that.size) {
            return false;
        }
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] == that.array[j]) {
                i++;
                j++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                return false;
            }
        }
        return i == this.size;
    }

    public IntSet union(IntSet that) {
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.appendSorted(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                result.appendSorted(that.array[j++]);
            } else {
                result.appendSorted(this.array[i]);
                i++;
                j++;
            }
        }
        while (i < this.size) {
            result.appendSorted(this.array[i++]);
        }
        while (j < that.size) {
            result.appendSorted(that.array[j++]);
        }
        return result;
    }

    public IntSet intersection(IntSet that) {
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] == that.array[j]) {
                result.appendSorted(this.array[i]);
                i++;
                j++;
            } else if (this.array[i] < that.array[j]) {
                i++;
            } else {
                j++;
            }
        }
        return result;
    }

    public IntSet difference(IntSet that) {
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.appendSorted(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                i++;
                j++;
            }
        }
        while (i < this.size) {
            result.appendSorted(this.array[i++]);
        }
        return result;
    }

    public IntSet symmetricDifference(IntSet that) {
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.appendSorted(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                result.appendSorted(that.array[j++]);
            } else {
                i++;
                j++;
            }
        }
        while (i < this.size) {
            result.appendSorted(this.array[i++]);
        }
        while (j < that.size) {
            result.appendSorted(that.array[j++]);
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size - 1; i++) {
            s.append(array[i] + ", ");
        }
        if (size > 0) {
            s.append(array[size - 1]);
        }
        s.append("}");
        return s.toString();
    }

    public int min() {
        if (isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return array[0];
    }

    public int max() {
        if (isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return array[size - 1];
    }

    public int[] toArray() {
        int[] copy = new int[size];
        for (int i = 0; i < size; i++) {
            copy[i] = array[i];
        }
        return copy;
    }

    static void main() {
        IntSet a = new IntSet();
        a.add(5);
        a.add(1);
        a.add(3);
        a.add(3);
        System.out.println("A = " + a);
        System.out.println("min = " + a.min() + ", max = " + a.max());
    }
}
