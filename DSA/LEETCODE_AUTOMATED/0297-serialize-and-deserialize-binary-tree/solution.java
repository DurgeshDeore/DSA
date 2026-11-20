/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    public ArrayList<String> tree = new ArrayList<>();

    public void dfs1(TreeNode root){
        if(root == null) {
            tree.add("null");
            return;
        }

        tree.add(String.valueOf(root.val));

        dfs1(root.left);
        dfs1(root.right);
    }
    
    public String serialize(TreeNode root) { // Encodes a tree to a single string.
        tree.clear();
        dfs1(root);
        return String.join(",", tree);
    }

    public TreeNode dfs2(String[] arr, int[] i){
        if(i[0] >= arr.length || arr[i[0]].equals("null")) {
            i[0]+=1;
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(arr[i[0]]));
        i[0]+=1;
        
        root.left = dfs2(arr, i);
        root.right = dfs2(arr, i);

        return root;
    }
    
    public TreeNode deserialize(String data) { // Decodes your encoded data to tree.
        if(data.isEmpty()) return null;
        String[] arr = data.split(",");
        return dfs2(arr, new int[]{0});
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
