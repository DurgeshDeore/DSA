class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length, maxLen = 1, noOfSeq = 0;
        int[] dp = new int[n];
        int[] ways = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(ways, 1);

        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                if(nums[i] > nums[j]){
                    if(dp[i] == dp[j]+1) {
                        ways[i] += ways[j];
                    }else if(dp[i] < dp[j]+1) {
                        ways[i] = ways[j];
                        dp[i] = dp[j]+1;
                    }
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }

        for(int i=0; i<n; i++){
            if(dp[i] == maxLen) 
                noOfSeq += ways[i];
        }

        return noOfSeq;
    }
}
