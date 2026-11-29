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
    public void inorder(TreeNode root, List<Integer> list){
        if(root == null)return;
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
    public TreeNode insert(List<Integer> list, int s, int e){
        if(s>e){
            return null;
        }
        int mid = s + (e-s)/2;
        TreeNode root = new TreeNode(list.get(mid));
        root.left = insert(list,s, mid-1);
        root.right = insert(list, mid+1, e);

        return root;
    }
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);

        int s = 0, e = list.size()-1;
        root = insert(list, s,e);

        return root;
        
    }
}