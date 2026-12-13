public class Priority implements Comparable<Priority>{
    int el;
    int freq;
    Priority(int el, int freq){
        this.el = el;
        this.freq= freq;
    }
    @Override
    public int compareTo(Priority p2){
        //max heap - highest freq el has high priority// 
        return p2.freq - this.freq;
    }

}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> m = new HashMap<>(); //no, freq

        for(int i=0; i<nums.length; i++){
            m.put(nums[i], m.getOrDefault(nums[i], 0)+1);
        }

        PriorityQueue<Priority> pq = new PriorityQueue<>();

        for (Map.Entry<Integer, Integer> pair : m.entrySet()) {
            pq.add(new Priority(pair.getKey(), pair.getValue()));
        }

        int[] ans = new int[k];

        for(int i=0; i<k; i++ ){
            ans[i]= pq.remove().el; //hishest freq el is stored to ans[i]
        }
        return ans;
    }
}