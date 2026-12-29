class MyQueue {
    Stack<Integer> q;
    Stack<Integer> st;
    static int size;
    public MyQueue() {
        st = new Stack<>();
        q = new Stack<>(); 
        size = 0;
    }
    
    public void push(int x) {
        size++;
        q.push(x);
    }
    
    public int pop() {
        size--;
        while(q.size() > 1) st.push(q.pop());
        int top = q.pop();
        while(!st.isEmpty()) q.push(st.pop());
        return top;
    }
    
    public int peek() {
        while(q.size()>1) st.push(q.pop());
        int top = q.peek();
        while(!st.isEmpty()) q.push(st.pop());
        return top;
    }
    
    public boolean empty() {
        return size == 0;
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */