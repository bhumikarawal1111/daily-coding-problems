/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode insert(int[] nums, int st, int end){
        if(st>end){
            return null;
        }
        int mid = st + (end - st)/2;

        TreeNode root = new TreeNode(nums[mid]);
        root.left = insert(nums, st, mid-1);
        root.right = insert(nums, mid+1, end);

        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        int n = nums.length;
        int st =0;
        int end = n-1;

        TreeNode root = insert(nums, st, end);
        return root;
    }
}