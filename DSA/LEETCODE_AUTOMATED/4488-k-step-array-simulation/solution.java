class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        
        for(int j=0; j<k; j++){
            int[] copy = nums.clone();
            
            for(int i=0; i<n; i++){
                if(i > 0 && nums[i] > nums[i - 1]) copy[i] += 1;
                if(i < n-1 && nums[i] <= nums[i + 1]) copy[i] -= 1;
            }
            nums = copy;
        }
        
        return nums;
    }
}
