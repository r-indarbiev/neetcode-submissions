class MinStack {

    private Stack<Integer> tmp = new Stack<>();
    Node min = null;

    public MinStack() {
        
    }
    
    public void push(int val) {
        tmp.push(val);

        if (min == null || val <= min.getValue()) {
            Node next = min;
            min = new Node(val);
            min.setNext(next);
        };
    }
    
    public void pop() {
        int val = tmp.pop();

        if (min.getValue() == val) {
            min = min.getNext();
        };
    }
    
    public int top() {
        return tmp.peek();
    }
    
    public int getMin() {
        return min.getValue();
    }
}

private class Node {
    private int val;
    private Node next = null;

    public Node(int val) {
        this.val = val;
    }

    public int getValue() {
        return val;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}