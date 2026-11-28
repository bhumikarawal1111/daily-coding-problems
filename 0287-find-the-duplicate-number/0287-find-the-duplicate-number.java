class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        int slow = nums[0], fast = nums[0];
        do{
            slow = nums[slow]; //+1
            fast = nums[nums[fast]]; //+2
        }while(slow!=fast);
        
        //when slow == fast
        //slow reinitialize to idx 0
        slow = nums[0];
        //check again slow == fast happening where
        while(slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }
        //return slow or fast where they will be equal again, cycle starts
        return slow;  //TC = O(N) // SC = O(1)
    }
}