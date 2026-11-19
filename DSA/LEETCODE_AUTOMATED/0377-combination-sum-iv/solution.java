class Solution {
    // public int cnt;
    public int backtrack(int[] nums, int target, int i){
        if(target == 0) return 1;
        if(i >= nums.length || target < 0) return 0;
        int take = 0;
        if(target >= nums[i]){
            take = backtrack(nums, target - nums[i], 0);
        }
        int nonTake = backtrack(nums, target, i+1);
        return take + nonTake;
    }
    public int combinationSum4(int[] nums, int target) {
        // return backtrack(nums, target, 0); //not working for this
        int[] dp = new int[target+1];
        dp[0] = 1;
        for(int sum=1; sum < target+1; sum++){
            for(int num: nums){
                if(sum >= num)
                    dp[sum] += dp[sum-num];
            }
        }
        return dp[target];
    }
}
