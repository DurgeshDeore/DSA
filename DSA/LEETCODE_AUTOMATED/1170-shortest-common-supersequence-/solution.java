class Solution {
    public int[][] getLcs(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(text1.charAt(i-1) == text2.charAt(j-1))
                    dp[i][j] = 1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }
        return dp;
    }
    public String shortestCommonSupersequence(String str1, String str2) {
        if(str1.equals(str2)) return str1;
        int n = str1.length(), m = str2.length();
        int i = n, j = m;
        int[][] dp = getLcs(str1, str2);
        StringBuilder scss = new StringBuilder();
        while(i > 0 && j > 0){
            if(str1.charAt(i-1) == str2.charAt(j-1)){
                scss.append(str1.charAt(i-1));
                i-=1;
                j-=1;
            }else if(dp[i-1][j] > dp[i][j-1]){
                scss.append(str1.charAt(i-1));
                i-=1;
            }else{
                scss.append(str2.charAt(j-1));
                j-=1;
            }
        }
        while(i > 0){
            scss.append(str1.charAt(i-1));
            i-=1;
        }
        while(j > 0){
            scss.append(str2.charAt(j-1));
            j-=1;
        }
        return scss.reverse().toString();
    }
}
