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
        if(rootX != rootY) parent[rootX] = rootY;
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int m = requests.length;
        boolean[] ans = new boolean[m];
        dsu(n);
        for(int i=0; i<m; i++){
            int[] req = requests[i];
            int rootX = find(req[0]), rootY = find(req[1]);
            boolean isFriends = true;
            for(int[] res: restrictions){
                int rootU = find(res[0]), rootV = find(res[1]);
                if((rootU == rootX && rootV == rootY) || (rootV == rootX && rootU == rootY)){
                    isFriends = false;
                    break;
                }
            }
            if(isFriends) union(req[0], req[1]);
            ans[i] = isFriends;
        }
        return ans;
    }
    // 0 -> 4
    // 1 -> 2, 3
    // 3 -> 4
}
