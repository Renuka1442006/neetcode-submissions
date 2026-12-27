class MinStack {
    Stack<Integer> stack1;
    Stack<Integer> stack2;
    public MinStack() {
       stack1=new Stack<>();
       stack2=new Stack<>();
    }
    
    public void push(int val) {
        stack1.push(val);
        if(stack2.isEmpty() || val<=stack2.peek())
        {
            stack2.push(val);
        }
    }
    
    public void pop() {
        int top=stack1.pop();
        if(top == stack2.peek())
        {
            stack2.pop();
        }
    }
    
    public int top() {
        if(!stack1.isEmpty())
            return stack1.peek();
        return 0;
    }
    
    public int getMin() {
        if(!stack2.isEmpty())
            return stack2.peek();
        return 0;
    }
}
