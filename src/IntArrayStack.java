public class IntArrayStack implements IntStack {
    private IntArray array;

    public IntArrayStack() {
        array = new IntArray();
    }

    @Override
    public void push(int x) {
        array.addLast(x);
    }

    @Override
    public int pop() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return array.removeLast();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return array.get(array.getSize() - 1);
    }

    @Override
    public boolean empty() {
        return array.isEmpty();
    }
}
