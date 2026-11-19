class Solution {
    public int helper(int[] nums, int st, int end){
        int prev2 = nums[st];
        int prev1 = Math.max(nums[st], nums[st+1]);
        for(int i=st+2; i<end; i++){
            int cur = Math.max(prev1, prev2+nums[i]);
            prev2 = prev1; 
            prev1 = cur;
        }
        return prev1;
    }
    public int helper2(int[] nums){
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for(int i=2; i<n; i++){
            dp[i] = Math.max(dp[i-2]+nums[i], dp[i-1]);
        }
        return dp[n-1];
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        if(n == 2) return Math.max(nums[0], nums[1]);
        if(n == 3) return Math.max(nums[2], Math.max(nums[0], nums[1]));

        int k=0, j=0;
        int[] n1 = new int[n-1];
        int[] n2 = new int[n-1];

        for(int i=0; i<n; i++){
            if(0 <= i && i < n-1) n1[j++] = nums[i];
            if(1 <= i) n2[k++] = nums[i];
        }
        // return Math.max(helper(nums, 0, n-1), helper(nums, 1, n));
        return Math.max(helper2(n1), helper2(n2));
    }
}
