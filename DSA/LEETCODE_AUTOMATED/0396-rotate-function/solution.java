class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length; 
        long res = Integer.MIN_VALUE;
        if(n == 1) return 0;
        if(n == 2) return Math.max(nums[0], nums[1]);
        
        // for(int i=0; i<n; i++){
        //     int cur = 0, k = 1;
        //     for(int j=i+1; j<n; j++, k++) cur += (nums[j]*k);
        //     k = n-1;
        //     for(int j=i-1; j>=0; j--, k--) cur += (nums[j]*k);
        //     res = Math.max(res, cur);
        // }

        // math formula - f(i) = f(i-1) + sum - n * nums[n-1];
        int sum = 0, mod = (int) 1e9+7;
        long[] dp = new long[n+1];
        for(int i=0; i<n; i++){
            sum += nums[i];
            dp[n] += nums[i] * i;
        }
        res = dp[n];
        for(int i=n-1; i>0; i--){
            dp[i] = (dp[i+1] + sum - n * nums[i]);
            res = Math.max(res, dp[i]);
        }
        return (int)res;
    }
}
