class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int cnt = 0;
        int[] prefixSum = new int[n];

        prefixSum[0] = nums[0];
        for(int i=1; i<n; i++){
            prefixSum[i] = prefixSum[i-1] +nums[i];
        }

        // Step 2: PrefixSum -> Frequency

        HashMap<Integer, Integer> map = new HashMap<>(); //PS-Freq
        for(int j=0; j<n ; j++){
            if(prefixSum[j] == k)cnt++;

            int val = prefixSum[j] - k;
            if(map.containsKey(val)){
                cnt += map.get(val); //val is key freq is value
            }
            // Safely increment frequency without resetting existing counts
            map.put(prefixSum[j], map.getOrDefault(prefixSum[j], 0) + 1);
        }
        return cnt;
        
    }
}