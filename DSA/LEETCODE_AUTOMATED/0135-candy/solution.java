class Solution {
    public int candy(int[] ratings) {
        // left pass + right pass
        int n = ratings.length, candy = 0;
        int[] candys = new int[n];

        Arrays.fill(candys, 1);
        for(int i=n-2; i>=0; i--){
            if(ratings[i] > ratings[i+1])
                candys[i] = 1+candys[i+1];
        }

        for(int i=1; i<n; i++){
            if(ratings[i] > ratings[i-1])
                candys[i] = Math.max(candys[i], 1+candys[i-1]);
        }

        for(int c: candys) 
            candy += c;

        return candy;
    }
}
