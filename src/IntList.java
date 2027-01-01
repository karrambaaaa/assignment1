public class IntList {
    int size;
    Node head;

    public IntList() {
        size = 0;
        head = null;
    }

    public IntList(int[] array) {
        size = 0;
        head = null;
        if (array != null) {
            addAll(array);
        }
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int x) {
        head = new Node(x, head);
        size++;
    }

    public void addLast(int x) {
        Node last = new Node(x, null);
        if (head == null) {
            head = last;
        } else {
            Node i = head;
            while (i.next != null) {
                i = i.next;
            }
            i.next = last;
        }
        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while (i != null) {
            s.append(i.x);
            s.append("->");
            i = i.next;
        }
        s.append("null");
        return s.toString();
    }

    public void add(int i, int x) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
        }
        if (i == 0) {
            addFirst(x);
            return;
        }
        Node curr = head;
        for (int idx = 0; idx < i - 1; idx++) {
            curr = curr.next;
        }
        curr.next = new Node(x, curr.next);
        size++;
    }

    public int removeFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        int removed = head.x;
        head = head.next;
        size--;
        return removed;
    }

    public int removeLast() {
        if (head == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if (head.next == null) {
            int removed = head.x;
            head = null;
            size--;
            return removed;
        }
        Node curr = head;
        while (curr.next.next != null) {
            curr = curr.next;
        }
        int removed = curr.next.x;
        curr.next = null;
        size--;
        return removed;
    }

    public int remove(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
        }
        if (i == 0) {
            return removeFirst();
        }
        Node curr = head;
        for (int idx = 0; idx < i - 1; idx++) {
            curr = curr.next;
        }
        int removed = curr.next.x;
        curr.next = curr.next.next;
        size--;
        return removed;
    }

    public int get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
        }
        Node curr = head;
        for (int idx = 0; idx < i; idx++) {
            curr = curr.next;
        }
        return curr.x;
    }

    public int set(int i, int x) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + size);
        }
        Node curr = head;
        for (int idx = 0; idx < i; idx++) {
            curr = curr.next;
        }
        int old = curr.x;
        curr.x = x;
        return old;
    }

    public void reverse() {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void removeElements(int x) {
        while (head != null && head.x == x) {
            head
