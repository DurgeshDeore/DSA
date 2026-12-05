class Solution {
    // public int[] memo;
    public HashMap<Long, Integer> memo; 
    public int minOpr(long n){
        // if(n < 1) return Integer.MAX_VALUE;
        if(n == 1) return 0;
        if(memo.containsKey(n)) return memo.get(n);
        int opr = 0;
        if(n%2 == 0){
            opr = 1 + minOpr(n >> 1);
        }else{
            int increament = 1 + minOpr(n+1);
            int decreament = 1 + minOpr(n-1);
            opr = Math.min(increament, decreament);
        }
        memo.put(n, opr);
        return opr;
    }
    public int integerReplacement(int n) {
        if(n <= 3) return n-1;
        // memo = new int[n+(n/3)];
        // Arrays.fill(memo, -1);
        memo = new HashMap<>();
        for(int i=1; i<4; i++)
            memo.put((long)i, i-1);
        return minOpr((long)n);
    }
}
