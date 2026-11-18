class Solution {
    public List<List<Integer>> res;
    public void backtrack(List<Integer> cur, int k, int target, int i){
        if(target == 0 && cur.size() == k){
            res.add(new ArrayList<>(cur));
            return;
        }
        if(cur.size() > k || i == 10) return;
        if(target-i >= 0){
            cur.add(i);
            backtrack(cur, k, target-i, i+1);
            cur.remove(cur.size()-1);
        }
        backtrack(cur, k, target, i+1);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        res = new ArrayList<>();
        backtrack(new ArrayList<>(), k, n, 1);
        return res;
    }
}
