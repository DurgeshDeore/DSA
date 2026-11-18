class Solution {
    public List<List<Integer>> res;

    public void backtrack(int[] nums, List<Integer> cur, int target, int i) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (i >= nums.length || target < 0)
            return;
        cur.add(nums[i]);
        backtrack(nums, cur, target - nums[i], i + 1);
        cur.remove(cur.size() - 1);
        while (i+1 < nums.length && nums[i] == nums[i + 1])
            i += 1;
        backtrack(nums, cur,target, i + 1);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, new ArrayList<>(), target, 0);
        return res;
    }
}
