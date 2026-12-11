class MinStack {
   
    Stack<Long> s = new Stack<>();
    long minVal = Long.MAX_VALUE;

    public MinStack() {
        
    }
    
    public void push(int value) {
        long val = value;

        if(s.isEmpty()){
            s.push(val);
            minVal = val;
        }
        else if(val < minVal){
            s.push(2*val-minVal);
            minVal = val;
        }else{
            s.push(val);
        }
        
    }
    
    public void pop() {
        if(s.peek() < minVal){
            minVal = 2*minVal-s.peek();
        }
        s.pop();
    }
    
    public int top() {
        if(s.peek() < minVal){
            return (int)minVal;
        }else{
            return s.peek().intValue();
        }
        
    }
    
    public int getMin() {
        return (int)minVal;
        
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */