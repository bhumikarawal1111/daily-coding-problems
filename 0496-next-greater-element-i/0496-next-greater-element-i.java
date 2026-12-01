class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1 = nums1.length; 
        int n2 = nums2.length; 

        int ans[]= new int[10001];

        Stack<Integer> s = new Stack<>();

        for(int i=n2-1; i>=0; i--){

            while(s.size()>0 && s.peek() <= nums2[i]){
                s.pop();
            }
            ans[nums2[i]] = s.isEmpty()?-1 : s.peek();
            s.push(nums2[i]);

        }
        for (int i = 0; i < n1; i++) {
            nums1[i] = ans[nums1[i]];
        }

        return nums1;
        
    }
}