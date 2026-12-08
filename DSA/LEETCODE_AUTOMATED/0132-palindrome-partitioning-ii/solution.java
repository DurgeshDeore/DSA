class Solution {
    public int n;
    public int[] memo;
    
    public boolean isPal(String s){
        int l=0, r=s.length()-1;
        while(l<r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l += 1; r -= 1; 
        }
        return true;
    }

    public int fun(String s, int i){
        if(i == n) return 0;
        if(memo[i] != Integer.MAX_VALUE) return memo[i];
        int min_cnt = Integer.MAX_VALUE;
        for(int j=i+1; j<=n; j++){
            if(isPal(s.substring(i, j))){
                int cur_cnt = 1 + fun(s, j);
                min_cnt = Math.min(min_cnt, cur_cnt);
            }
        }
        return memo[i] = min_cnt;
    }

    public int minCut(String s) {
        n = s.length();
        // memo = new int[n];
        // Arrays.fill(memo, Integer.MAX_VALUE);
        // return fun(s, 0)-1;
        int[] dp = new int[n+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[n] = 0; // base case

        for(int i=n-1; i>=0; i--){
            for(int j=i+1; j<=n; j++){
                if(isPal(s.substring(i, j))){
                    if(dp[j] != Integer.MAX_VALUE){
                        dp[i] = Math.min(dp[i], 1+dp[j]);
                    }
                }
            }
        }

        return dp[0]-1;
    }
}
