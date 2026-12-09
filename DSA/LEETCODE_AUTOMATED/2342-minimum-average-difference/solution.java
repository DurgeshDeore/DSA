class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, min_idx = -1;
        if(n == 1) return 0;
        long min_diff = Long.MAX_VALUE;
        long[] pre_sum = new long[n];

        for(int i=0; i<n; i++)
            pre_sum[i] = (i == 0)? nums[i]: pre_sum[i-1] + nums[i];

        for(int i=0; i<n; i++){
            long avg1 = (pre_sum[i] / (i+1)), avg2 = (i == n - 1) ? 0: ((pre_sum[n-1] - pre_sum[i]) / (n-i-1));
            long cur_diff = Math.abs(avg1 - avg2);
            if(cur_diff < min_diff){
                min_diff = cur_diff;
                min_idx = i;
            }
        }
        return min_idx;
    }
    // 2 7 10
}
