class Solution {
    HashMap<Integer, HashSet<Integer>> parent = new HashMap<>();

    public void dfs(HashSet<Integer> vis, int i){
        vis.add(i);
        for(int neg: parent.get(i)){
            if(!vis.contains(neg))
                dfs(vis, neg);
        }
    }
    public int minOperations(int[] nums) {
        int opr = 0, r = nums.length-1, l = 0, tota_componant = 0;
        HashSet<Integer> vis = new HashSet<>();
        
        while(l < r){
            if(nums[l] != nums[r]) {
                parent.putIfAbsent(nums[l], new HashSet<>());
                parent.putIfAbsent(nums[r], new HashSet<>());
                parent.get(nums[l]).add(nums[r]);
                parent.get(nums[r]).add(nums[l]);
            }
            l+= 1;
            r-= 1;
        }

        for(int i: parent.keySet()){
            if(!vis.contains(i)){
                dfs(vis, i);
                tota_componant += 1;
            }
        }
        
        return parent.size() - tota_componant;
    }
}
