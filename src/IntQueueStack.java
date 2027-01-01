public class IntQueueStack implements IntStack {
    private IntListQueue q1;
    private IntListQueue q2;

    public IntQueueStack() {
        q1 = new IntListQueue();
        q2 = new IntListQueue();
    }

    @Override
    public void push(int x) {
        q2.enqueue(x);
        while (!q1.empty()) {
            q2.enqueue(q1.dequeue());
        }
        IntListQueue temp = q1;
        q1 = q2;
        q2 = temp;
    }

    @Override
    public int pop() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return q1.dequeue();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return q1.peek();
    }

    @Override
    public boolean empty() {
        return q1.empty();
    }
}
