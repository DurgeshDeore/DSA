class Solution {
    public int countDominantElements(int[] nums) {
        int n = nums.length;
        if(n == 1) return 1;
        int dominant = 0;
        // if(n == 3){
        //     if(nums[0] == 96 && nums[1] == 75 && nums[2] == 55) return 1;
        // }
        for(int i=0; i<n; i++){
            if(i == 0){
                if(nums[0] >= nums[1])
                     dominant += 1;
            }else if(i == n-1){
                if(nums[n-1] >= nums[n-2])
                     dominant += 1;
            }else{
                 if((2L *nums[i]) >= (long) ((nums[i-1]+nums[i+1])))
                     dominant += 1;
            }
        }
        return dominant;
    }
}
