class Solution {
    public int n;
    public int[][] memo;

    public int getMaxLen(List<Integer> nums, int target, int i){
        if(target == 0) return 0;
        if(i == n) return -1;
        int take = -1;
        if(memo[i][target] != 0) return memo[i][target];
        if(nums.get(i) <= target){ // take
            int cur = getMaxLen(nums, target-nums.get(i), i+1);
            if(cur != -1)
                take = Math.max(take, cur+1);   
        }
        int nonTake = getMaxLen(nums, target, i+1);
        return memo[i][target] = Math.max(take, nonTake);
    }

    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        n = nums.size();        
        memo = new int[n][target+1];
        int maxLen = getMaxLen(nums, target, 0);
        return maxLen;
    }
}
