import java.util.ArrayList;

// Custom Exceptions
class StackOverFlowException extends Exception {
    public StackOverFlowException(String message) {
        super(message);
    }
}

class EmptyStackException extends Exception {
    public EmptyStackException(String message) {
        super(message);
    }
}

public class Stack {

    private final int capacity;
    private final ArrayList<Integer> stack;

    public Stack(int capacity) {
        this.capacity = capacity;
        this.stack = new ArrayList<>();
    }

    public void push(int data) throws StackOverFlowException {
        if (stack.size() >= capacity) {
            throw new StackOverFlowException("Stack has reached its limit!");
        }

        stack.add(data);
    }

    public int pop() throws EmptyStackException {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Stack is Empty");
        }

        return stack.remove(stack.size() - 1);
    }

    public int top() throws EmptyStackException {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Stack is Empty");
        }

        return stack.get(stack.size() - 1);
    }

    public void display() {
        System.out.print("[ ");
        for (Integer val : stack) {
            System.out.print(val + " ");
        }
        System.out.println("]");
    }

    // Increment top 'nums' elements by 'value'
    public void increment(int nums, int value) {
        nums = Math.min(nums, stack.size());

        for (int i = stack.size() - 1; i >= stack.size() - nums; i--) {
            stack.set(i, stack.get(i) + value);
        }
    }

    public int size() {
        return stack.size();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}