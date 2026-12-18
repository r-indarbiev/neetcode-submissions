class MinStack {

    private Stack<Integer> tmp = new Stack<>();
    private Stack<Integer> mins = new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        tmp.push(val);

        if (mins.isEmpty() || val <= mins.peek()) mins.push(val);
    }
    
    public void pop() {
        int val = tmp.pop();
        if (mins.peek() == val) mins.pop();
    }
    
    public int top() {
        return tmp.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}
