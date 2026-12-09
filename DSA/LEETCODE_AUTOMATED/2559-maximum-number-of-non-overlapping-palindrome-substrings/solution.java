class Solution {
    public int n;
    public int[] memo;

    public boolean isPal(String s){
        int l=0, r=s.length()-1;
        while(l<=r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public int fun(String s, int k, int i){
        if(i >= n) return 0;
        if(memo[i] != -1) return memo[i];
        int max_val = fun(s, k, i+1); //non_take

        for(int j=i+k; j<=n; j++){
            if(isPal(s.substring(i, j))){
                int take = 1 + fun(s, k, j);
                max_val = Math.max(max_val, take);
            }
        }
        return memo[i] = max_val;
    }

    public int maxPalindromes(String s, int k) {
        n = s.length();
        if(k == 1) return n;
        // memo = new int[n];
        // Arrays.fill(memo, -1);
        // return fun(s, k, 0);
        int[] dp = new int[n+1];

        for(int i=n-1; i>=0; i--){
            dp[i] = dp[i+1];
            if( (i+k <= n) && (isPal(s.substring(i, i+k))) ){
                dp[i] = Math.max(dp[i], 1+dp[i+k]);
            }
            if( (i+k+1 <= n) && (isPal(s.substring(i, i+k+1))) ){
                dp[i] = Math.max(dp[i], 1+dp[i+k+1]);
            }
        }

        return dp[0];
    }
}
