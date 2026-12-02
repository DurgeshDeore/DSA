class Solution {
    public int[] parent;
    public void dsu(int n){
        parent = new int[n];
        for(int i=0; i<n; i++)
            parent[i] = i;
    }
    public int find(int x){
        if(parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }
    public boolean union(int x, int y){
        int rootX = find(x), rootY = find(y);
        if(rootX == rootY) return false;
        parent[rootX] = rootY;
        return true;
    }
    public int makeConnected(int n, int[][] connections) {
        int m = connections.length;
        if(n-1 > m) return -1; // not enough cabels
        dsu(n);
        int req = n;
        for(int[] con: connections){
            int rootX = find(con[0]), rootY = find(con[1]);
            if(union(con[0], con[1]))
                req -= 1;
        }
        return req-1;
    }
}
