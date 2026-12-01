class Solution {
    public int mod = (int) 1e9+7;
    public int countValidStrings(int n, int k) {
        long[] dp = new long[n+1];
        dp[0] = 26;
        for(int i=1; i<Math.min(n, k); i++){
            dp[i] = (dp[i-1] * 26) % mod;
        }
        for(int i=k; i<n; i++){
            dp[i] = (dp[i-1] * (25)) % mod;
        }
        return (int) dp[n-1];
    }
}
