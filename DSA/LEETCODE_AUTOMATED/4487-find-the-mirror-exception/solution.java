class Solution {
    public int revNum(int num){
        int rev = 0;
        while(num != 0){
            int ld = num%10;
            if(ld != 0) rev = (rev*10) + ld;
            num /= 10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        // if(n == 1) return -1;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: nums) map.put(num, map.getOrDefault(num, 0)+1);
        for(int num: nums){
            int rev = revNum(num);
            // if(rev == num && map.get(rev) == 1) return -1;
            if(map.getOrDefault(rev, 0) == 0) return num;
        }
        return -1;
    }
}
