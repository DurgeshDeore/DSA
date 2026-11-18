class Solution {
    List<List<Integer>> res;
    public void backtrack(int[] nums, List<Integer> cur, int curSum, int target, int i){
        if(i < 0) return;
        if(curSum == target) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if(nums[i]+curSum <= target){
            cur.add(nums[i]);
            backtrack(nums, cur, curSum+nums[i], target, i);
            cur.remove(cur.size()-1);
        }
        backtrack(nums, cur, curSum, target, i-1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        res = new ArrayList<>();
        backtrack(candidates, new ArrayList<>(), 0, target, candidates.length-1);
        return res;
    }
}
