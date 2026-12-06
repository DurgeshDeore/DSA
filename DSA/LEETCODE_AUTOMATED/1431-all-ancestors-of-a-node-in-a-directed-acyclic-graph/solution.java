class Solution {
    public List<List<Integer>> ancestors;

    public void dfs(List<List<Integer>> adj, boolean[] vis, int ancestor, int parent){
        vis[parent] = true;
        for(int child: adj.get(parent)){
            if(vis[child]) continue;
            ancestors.get(child).add(ancestor);
            dfs(adj, vis, ancestor, child);
        }
    }
    
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        ancestors = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();;
        for(int i=0; i<n; i++){
            ancestors.add(new ArrayList<>());
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge: edges)
            adj.get(edge[0]).add(edge[1]);
        
        for(int i=0; i<n; i++)
            dfs(adj, new boolean[n], i, i);

        return ancestors;
    }
}
