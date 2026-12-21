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
class BSTIterator {
    TreeNode root ;
     ArrayList<Integer> l;
    public void inorder(TreeNode root, ArrayList<Integer> l){
        if(root == null){
            return;
        }
        inorder(root.left, l);
        l.add(root.val);
        inorder(root.right, l);

    }

    public BSTIterator(TreeNode root) {
        l= new ArrayList<>();
        inorder(root,l);
        this.root = root;
        
    }
    
    public int next() {
        if(l.size()>0){
            return l.remove(0); //0th index
        }
        return -1;
        
    }
    
    public boolean hasNext() {
        if(l.size()>0){
            return true;
        }
        return false;
        
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */