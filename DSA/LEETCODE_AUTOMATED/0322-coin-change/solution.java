class Solution {
    public int backtrack(int[] coins, int[][] memo, int i, int amount){
        if(amount == 0) return 0;
        if(i < 0 || amount < 0) return Integer.MAX_VALUE;
        if(memo[i][amount] != -1) return memo[i][amount];
        int take = Integer.MAX_VALUE;
        if(coins[i] <= amount) {
            int min = backtrack(coins, memo, i, amount-coins[i]);
            if(min != Integer.MAX_VALUE)
                take = min + 1;
        }
        int nonTake = backtrack(coins, memo, i-1, amount);
        return memo[i][amount] = Math.min(take, nonTake);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        // backtrack
        // Arrays.sort(coins);
        int[][] memo = new int[n][amount+1];
        for(int i=0; i<n; i++) 
            Arrays.fill(memo[i], -1);
        // int[][] dp = new int[n][amount+1];

        int minCoins = backtrack(coins, memo, n-1, amount);
        return minCoins == Integer.MAX_VALUE? -1: minCoins; 

        // int[][] dp = new int[n][amount+1];
        // for(int i=0; i<n; i++){
        //     for(int j=)
        // }
    }
}
