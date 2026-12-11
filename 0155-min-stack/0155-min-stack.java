class Pair{
    int val;
    int minVal;
    Pair(int val, int minVal){
        this.val = val;
        this.minVal = minVal;
    }
}
class MinStack {
   
    Stack<Pair> s = new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int value) {
        if(s.isEmpty()){
            s.push(new Pair(value,value));
        }else{
        int minVal = Math.min(value, s.peek().minVal);
        s.push(new Pair(value, minVal));
        } 
    }
    
    public void pop() {
        s.pop();
        
    }
    
    public int top() {
        return s.peek().val;
        
    }
    
    public int getMin() {
        return s.peek().minVal;
        
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */