class Solution {
    public int[][] memo;
    public int fun(int[] prices, int fee, int take, int i){
        int n = prices.length;
        if(i == n) return 0;
        int buy = 0, sell = 0;
        if(memo[i][take] != -1) return memo[i][take];
        if(take == 1){
            buy = Math.max(-prices[i] + fun(prices, fee, 0, i+1), fun(prices, fee, 1, i+1));
        }else{
            sell = Math.max((prices[i] - fee) + fun(prices, fee, 1, i+1), fun(prices, fee, 0, i+1));
        }
        return memo[i][take] = Math.max(buy, sell);
    }
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        memo = new int[n+1][2];
        for(int i=0; i<n+1; i++){
            memo[i][0] = -1;
            memo[i][1] = -1;
        }
        return fun(prices, fee, 1, 0);
    }
}
