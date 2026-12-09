class Solution {
    public int n;
    public boolean[] memo;

    public boolean isPal(String s){
        int l=0, r=s.length()-1;
        while(l<=r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public boolean fun(String s, int rem_part, int i) {
        if(i == n) return rem_part == 0;
        if(rem_part == 0) return false;
        if(memo[i]) return memo[i];

        for(int j=i+1; j<=n; j++){
            if(isPal(s.substring(i,j))){
                if( fun(s, rem_part-1, j) ) return memo[i] = true;
            }
        } 

        return false;
    }

    public boolean checkPartitioning(String s) {
        n = s.length();
        // memo = new boolean[n+1];
        // return fun(s, 3, 0); TLE (86/92)
        
        boolean[][] isPal = new boolean[n][n];
        boolean[][] dp = new boolean[n+1][4];
        dp[n][0] = true;
        
        for(int i=n-1; i>=0; i--){ // 
            for(int j=i; j<n; j++){
                if( (s.charAt(i) == s.charAt(j)) && (j-i <= 2 || isPal[i+1][j-1]) ){
                    isPal[i][j] = true;
                }
            }
        }

        for(int i=n-1; i>=0; i--){
            for(int rem = 1; rem < 4; rem++){
                if(n-i < rem ) continue;
                for(int j=i; j<n; j++){
                    if(isPal[i][j] && dp[j+1][rem-1]){
                        dp[i][rem] = true;
                        break;
                    }
                }
            }
        }

        return dp[0][3];
    }
}
