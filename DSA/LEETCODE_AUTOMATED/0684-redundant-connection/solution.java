class Solution {
    public int[] parent;
    public void dsu(int n){
        parent = new int[n];
        for(int i=0; i<n; i++) parent[i] = i;
    }
    public int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public void union(int x, int y){
        int rootX = find(x), rootY = find(y);
        if(rootX != rootY)
            parent[rootX] = rootY;
    }
    public int[] findRedundantConnection(int[][] edges) {
        // union find
        int n = edges.length;
        dsu(n+1);
        int[] ans = new int[]{-1, -1};
        for(int[] edge: edges){
            int rootX = find(edge[0]), rootY = find(edge[1]);
            if(rootX != rootY){
                union(edge[0], edge[1]);
            }else{
                ans = new int[]{edge[0], edge[1]};
            }
        }
        return ans;
    }
}
