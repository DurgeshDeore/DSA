class Solution {
    public int[][] memo;
    public int func(int[] prices, int buy, int i){
        if(i == prices.length) return 0;
        int take = 0, nonTake = 0;
        if(memo[i][buy] != -1) return memo[i][buy];
        if(buy == 1) 
            take = Math.max(-prices[i] + func(prices, 0, i+1), func(prices, 1, i+1));
        else
            nonTake = Math.max(prices[i] + func(prices, 1, i+1), func(prices, 0, i+1));
        return memo[i][buy] = Math.max(take, nonTake);
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        memo = new int[n+1][2];
        for(int i=0; i<n+1; i++) 
            Arrays.fill(memo[i], -1);
        return func(prices, 1, 0);
    }
}
