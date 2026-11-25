class Solution {
    public long mod1 = 1_000_000_007L;
    public long mod2 = 1_000_000_009L;
    public long base1 = 1_000_19L;
    public long base2 = 1_000_43L;

    public boolean isUnique(int[] nums, int len){
        int n = nums.length;
        long hash1 = 0, hash2 = 0, power1 = 1, power2 = 1;
        HashMap<Long, Integer> map = new HashMap<>();

        for(int i=1; i<len; i++){ // cal pow 1 -> len
            power1 = (power1 * base1) % mod1;
            power2 = (power2 * base2) % mod2;
        }

        for(int i=0; i<len; i++){ // cal fist key/HAsh
            hash1 = (hash1 * base1 + nums[i]) % mod1;
            hash2 = (hash2 * base2 + nums[i]) % mod2;
        }

        long key = (hash1 << 32) | hash2;
        map.put(key, 1);

        for(int i=len; i<n; i++){
            int left = nums[i-len], right = nums[i];
            hash1 = ((hash1 - (left * power1) % mod1 + mod1) * base1 + right) % mod1;
            hash2 = ((hash2 - (left * power2) % mod2 + mod2) * base2 + right) % mod2;

            key = (hash1 << 32) | hash2;
            map.put(key, map.getOrDefault(key, 0)+1);
        }

        for(int freq: map.values()){
            if(freq == 1) return true;
        }

        return false;
    }
    public int smallestUniqueSubarray(int[] nums) {
        int res = nums.length, n = nums.length;
        int l = 1, r = n-1;
        while(l <= r){
            int m = l+(r-l) / 2;
            if(isUnique(nums, m)){
                res = m;
                r = m-1;
            }else{
                l = m+1;
            }
        }
        return res;
    }
}
