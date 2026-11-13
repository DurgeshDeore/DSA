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
    public ArrayList<TreeNode> res;
    public HashMap<String, Integer> map;

    public String helper(TreeNode root){
        if(root == null) return "*";
        String left = helper(root.left);
        String right = helper(root.right);
        String cur = root.val + "-" + left + "-" + right;
        map.put(cur, map.getOrDefault(cur, 0)+1);
        if(map.get(cur) == 2) res.add(root);
        return cur;
    }

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        res = new ArrayList<>();
        map = new HashMap<>();
        helper(root);
        return res;
    }
}
