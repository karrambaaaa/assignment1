public class IntListQueue implements IntQueue {
    private IntList list;

    public IntListQueue() {
        list = new IntList();
    }

    @Override
    public void enqueue(int x) {
        list.addLast(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return list.removeFirst();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return list.get(0);
    }

    @Override
    public boolean empty() {
        return list.isEmpty();
    }
}
