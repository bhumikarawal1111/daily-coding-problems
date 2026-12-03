class Solution {
     public class Pair implements Comparable<Pair>{
        int val;
        int idx;

        Pair(int val, int idx){
            this.val = val;
            this.idx = idx;
        }
        public int compareTo(Pair p2){
            //ascending
            // this.val-p2.val;

            //descending
            return p2.val - this.val;
        }
    }
    public int[] maxSlidingWindow(int[] arr, int k) {

        int n = arr.length;
        int[] res = new int[n-k+1];
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        //1- 1st window
        for(int i=0; i<k ; i++){
            pq.add(new Pair(arr[i], i));

        }
        res[0] = pq.peek().val;

        for(int i=k; i<n; i++){
            while(pq.size()>0 && pq.peek().idx <= i-k ){
                pq.remove();
            }
            pq.add(new Pair(arr[i], i));
            res[i-k+1] = pq.peek().val;
        }
        return res;
        
    }
}