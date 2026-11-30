class Solution {
    public int largestRectangleArea(int[] arr) {
        int n = arr.length;
        int maxArea =0;
        
        //right smaller nearest value

        Stack<Integer> s = new Stack<>();
        int right[] = new int[n];

        for(int i =n-1; i>=0; i--){
            while(s.size() >0 && arr[s.peek()] >= arr[i]){
                s.pop();
            }
              //s.peek = top element
              //when right boundry does not exist we will keep n instead of -1
            right[i] = s.isEmpty() ? n :s.peek();
            s.push(i);
        }

        //left smaller near element
        //to reuse above stack empty stack
        while(!s.isEmpty()){
            s.pop();
        }

        int left[] = new int[n];

        for(int i =0; i<n; i++){
            while(s.size() >0 && arr[s.peek()] >= arr[i]){
                s.pop();
            }
              //s.peek = top element
            left[i] = s.isEmpty()?-1:s.peek();
            s.push(i);
        }

        //
        for(int i=0; i<n ; i++) {
            //arr[i] = height //r-l-1 = width //r and l are indexes
            int area = arr[i] * (right[i] - left[i] -1);
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}