public class IntStackQueue implements IntQueue {
    private IntArrayStack s1;
    private IntArrayStack s2;

    public IntStackQueue() {
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    private void transfer() {
        while (!s1.empty()) {
            s2.push(s1.pop());
        }
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        if (s2.empty()) {
            transfer();
        }
        return s2.pop();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        if (s2.empty()) {
            transfer();
        }
        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }
}
