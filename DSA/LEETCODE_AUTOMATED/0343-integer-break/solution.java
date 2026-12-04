class Solution {
    public int[] memo;
    public int maxProd(int n){
        if(memo[n] != 0) return memo[n];
        int sum = 0, prod = 0;
        for(int i=1; i<=n; i++){
            int curSum = i + maxProd(n-i);
            int curProd = i * maxProd(n-i);
            sum = Math.max(curSum, sum);
            prod = Math.max(curProd, prod);
        }
        return memo[n] = Math.max(sum, prod);
    }
    public int integerBreak(int n) {
        if(n == 2 || n == 3) return n-1;
        memo = new int[n+1]; 
        return maxProd(n);
    }
}
