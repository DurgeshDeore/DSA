class Solution {
    public int[][][] memo;
    public int fun(int[] prices, int buy, int cap, int i){
        int n = prices.length;
        if(i == n || cap == 0) return 0;
        if(memo[i][buy][cap]!= -1) return memo[i][buy][cap];
        int take = 0, nonTake = 0;
        if(buy == 1){
            take = Math.max(-prices[i] + fun(prices, 0, cap, i+1),
                fun(prices, 1, cap, i+1));
        }else{
            nonTake = Math.max(prices[i] + fun(prices, 1, cap-1, i+1),
                fun(prices, 0, cap, i+1));
        }
        return memo[i][buy][cap] = Math.max(take, nonTake);
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        memo = new int[n+1][2][3];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < 2; j++) {
                Arrays.fill(memo[i][j], -1);
            }
        }
        return fun(prices, 1, 2, 0);
    }
}
