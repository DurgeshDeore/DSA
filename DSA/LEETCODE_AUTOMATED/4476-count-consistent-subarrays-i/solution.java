class Solution {
    public int countConsistent(int[] nums) {
        int cnt = 0, n = nums.length;
        for(int i=0; i<n; i++){
            int min = nums[i], and = nums[i];
            for(int j=i; j<n; j++) {
                min = Math.min(min, nums[j]);
                and &= nums[j];
                if(min == and) cnt += 1;
            }            
        }
        return cnt;
    }
}
