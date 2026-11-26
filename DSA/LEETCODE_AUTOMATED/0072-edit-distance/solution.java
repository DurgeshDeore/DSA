class Solution {
    public int[][] memo;
    public int fun(String word1, String word2, int n, int m){
        if(n == 0) return m;
        if(m == 0) return n;
        if(memo[n][m] != -1) return memo[n][m];
        if(word1.charAt(n - 1) == word2.charAt(m - 1)){
            return fun(word1, word2, n-1, m-1);
        }
        int insert = fun(word1, word2, n, m-1);
        int delete = fun(word1, word2, n-1, m);
        int replace = fun(word1, word2, n-1, m-1);

        return memo[n][m] = 1 + Math.min(insert, Math.min(delete, replace));
    }
    public int minDistance(String word1, String word2) {
        int n=word1.length(), m=word2.length();
        // memo = new int[n+1][m+1];
        // for(int i=0; i<n+1; i++)
        //     Arrays.fill(memo[i], -1);
        // // approach 1: use dp to find the lcs WA
        // return fun(word1, word2, n, m); // TLE (27/1149)

        int[][] dp = new int[n+1][m+1]; // tabulation
        for(int i=0; i<n+1; i++) 
            dp[i][0] = i;
        for(int j=0; j<m+1; j++)
            dp[0][j] = j;
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(word1.charAt(i - 1) == word2.charAt(j - 1)){
                    dp[i][j] = dp[i-1][j-1];
                }else{
                    int insert = dp[i][j-1];
                    int delete = dp[i-1][j];
                    int replace = dp[i-1][j-1];
                    dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
                }
            }
        }
        return dp[n][m];
    }
}
