class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length, alice = 0, bob = 0;
        String[] res = new String[n];
        for(int i=0; i<n; i++){
            if(rain[i] == 0){
                res[i] = "None";
                continue;
            }
            if(i < n-1 && rain[i] == rain[i + 1]) {
                if(alice <= bob) {
                    res[i] = "Alice";
                    alice+=1;
                }else {
                    res[i] = "Bob";
                    bob += 1;
                }
                continue;
            }
            res[i] = "Bob";
            bob += 1;
            continue;
        }
        return res;
    }
}
