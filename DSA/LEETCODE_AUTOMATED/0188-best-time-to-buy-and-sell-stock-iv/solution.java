class Solution {
    public int[][][] memo;
    public int fun(int[] prices, int take, int k, int i){
        int n = prices.length;
        if(i == n || k == 0) return 0;
        if(memo[i][take][k] != -1) return memo[i][take][k];
        int buy = 0, sell = 0;
        if(take == 1){
            buy = Math.max(-prices[i] + fun(prices, 0, k, i+1), fun(prices, 1, k, i+1));
        }else{
            sell = Math.max(prices[i] + fun(prices, 1, k-1, i+1), fun(prices, 0, k, i+1));
        }
        return memo[i][take][k] = Math.max(buy, sell);
    }
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        memo = new int[n+1][2][k+1];
        for(int i=0; i<n+1; i++){
            Arrays.fill(memo[i][0], -1);
            Arrays.fill(memo[i][1], -1);
        }
        return fun(prices, 1, k, 0);
    }
}
