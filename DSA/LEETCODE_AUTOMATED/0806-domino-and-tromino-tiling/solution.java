class Solution {
    // public int fun(int n){
        // if(n == 1) return 1;
        // if(n == 2) return 2;
        // if(n == 3) return 5;
        // return (int) (2* numTilings(n-1) + numTilings(n-3)) % mod; 
    // }
    public int mod = (int) 1e9+7;
    public int numTilings(int n) {
        if(n == 1) return 1;
        if(n == 2) return 2;
        if(n == 3) return 5;
        long[] dp = new long[n+1];
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 5;
        for(int i=4; i<=n; i++){
            dp[i] = (2* dp[i-1] + dp[i-3]) % mod;
        }
        return (int) dp[n];
    }
}
