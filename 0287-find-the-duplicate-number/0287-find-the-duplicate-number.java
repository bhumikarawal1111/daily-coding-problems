class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){ //el->freq
            int el = nums[i];
            if(map.containsKey(el)){
                return el;
            }else{
                map.put(el,0);
            }
        }
        return -1;
    }
}