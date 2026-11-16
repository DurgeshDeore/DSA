class Solution {
    public int numTrees(int n) {
        if(n <= 1) return 1;
        // int cnt = 0;
        // for(int root=1; root<=n; root++){
        //     cnt += numTrees(root-1) * numTrees(n-root);
        // }
        // return cnt;
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        for(int i=2; i<=n; i++){
            dp[i] = 0;
            for(int j=1; j<=i; j++){
                dp[i] += dp[j-1] * dp[i-j]; // dp[j-1] - left subtree & dp[i-j] is right subtree
                // similar indx such as flattern tree
            }
        }
        return dp[n];
    }
}
