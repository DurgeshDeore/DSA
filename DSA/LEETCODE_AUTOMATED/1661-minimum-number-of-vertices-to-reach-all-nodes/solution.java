class Solution {
    public List<Integer> res; 
    public void dfs(List<List<Integer>> adj, boolean[] vis, int i){
        vis[i] = true;
        for(int n: adj.get(i)){
            if(!vis[n])
                dfs(adj, vis, n);
        }
    }
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        List<Integer> res = new ArrayList<>();
        int[] inDeg = new int[n];

        // try all dfs
        // List<List<Integer>> adj = new ArrayList<>();
        // boolean[] rechable = new boolean[n];

        // for(int i=0; i<n; i++){
        //     adj.add(new ArrayList<>());
        // }
        // for(List<Integer> edge: edges){
        //     adj.get(edge.get(0)).add(edge.get(1));
        // }
        // for(int i=0; i<n; i++){
        //     boolean[] vis = new boolean[n];
        //     dfs(adj, vis, i);
        //     vis[i] = false;
        //     for(int j=0; j<n; j++){
        //         if(vis[j])
        //             rechable[j] = true;
        //     }
        // }
        // for(int i=0; i<n; i++){
        //     if(!rechable[i])
        //         res.add(i);
        // }

        // in degres cal
        for(List<Integer> edge: edges){
            inDeg[edge.get(1)] += 1;
        }
        for(int i=0; i<n; i++){
            if(inDeg[i] == 0)
                res.add(i);
        }
        return res;
    }
}
