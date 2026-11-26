class Solution {
    public boolean[][] memo;

    public boolean fun(String s, String p, int i, int j){
        if(i < 0 && j < 0) return true;
        if(i < 0 && j >= 0){
            for(int k=j; k>=0; k--){
                if(p.charAt(k) != '*') 
                    return false;
            }
            return true;
        }
        if(j < 0 && i >= 0) return false;

        if(memo[i][j]) return memo[i][j];

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
            if(fun(s, p, i-1, j-1)) return memo[i][j] = true;
        }
        if(p.charAt(j) == '*'){
            if(fun(s, p, i, j-1)) return memo[i][j] = true; // empty
            if(fun(s, p, i-1, j)) return memo[i][j] = true; // for seq
        }
        return false;
    }

    public boolean isMatch(String s, String p) {
        int n = s.length(), m = p.length();
        // memo = new boolean[n+1][m+1];  // TLE (1639/1812)
        // return fun(s, p, n-1, m-1);

        boolean[][] dp = new boolean[n+1][m+1]; //tabulation

        dp[0][0] = true; // base case if(i < 0 && j < 0) return true;

        for(int j=1; j<m+1; j++){ // fist *** to true for "" substr mathching 
            if(p.charAt(j-1) == '*')
                dp[0][j] = dp[0][j-1];
        }

        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?'){
                    dp[i][j] = dp[i-1][j-1];
                }
                if(p.charAt(j-1) == '*'){
                    boolean empty = dp[i][j-1], seq = dp[i-1][j];
                    dp[i][j] = empty || seq;
                }
            }
        }

        return dp[n][m];
    }
}
