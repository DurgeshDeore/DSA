class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) map.put(nums[i], i);
        for(int[] opr: operations){
            int pos = map.get(opr[0]);
            map.remove(opr[0]);
            nums[pos] = opr[1];
            map.put(opr[1], pos);
        }
        return nums;
    }
}
