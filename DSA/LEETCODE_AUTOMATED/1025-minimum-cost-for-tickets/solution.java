class Solution {
    public int[][] memo;
    public int minDays(int[] days, int[] costs, int exp, int i){
        if(i >= days.length) return 0;
        if(exp >= days[i]) return minDays(days, costs, exp, i+1);
        if(memo[i][exp] != 0) return memo[i][exp];

        int pass1 = costs[0] + minDays(days, costs, days[i], i+1);
        int pass2 = costs[1] + minDays(days, costs, days[i]+6, i+1);
        int pass3 = costs[2] + minDays(days, costs, days[i]+29, i+1);

        return memo[i][exp] = Math.min(pass1, Math.min(pass2, pass3));
    }
    public int mincostTickets(int[] days, int[] costs) {
        memo = new int[days.length][366];
        return minDays(days, costs, 0, 0);
    }
}
