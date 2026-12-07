class Solution {
    public boolean isPredecessor(String sub, String sup){
        if(sub.length()+1 != sup.length()) return false;
        
        int m = sub.length()-1, n = sup.length()-1;

        while(m >= 0 && n >= 0){
            if(sub.charAt(m) == sup.charAt(n)){
                m--;
                n--;
            }else{
                n--;
            }
        }
        return m < 0;
    }
    public int longestStrChain(String[] words) {
        // dp pattern - lis
        int n = words.length, maxLen = 1;
        int[] dp = new int[n];

        Arrays.fill(dp, 1);
        Arrays.sort(words, (a, b) -> a.length() - b.length());

        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                if(isPredecessor(words[j], words[i]))
                    dp[i] = Math.max(dp[i], dp[j]+1);
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }
}
