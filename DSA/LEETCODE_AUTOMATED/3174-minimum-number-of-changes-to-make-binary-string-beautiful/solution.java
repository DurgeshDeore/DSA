class Solution {
    public int minChanges(String s) {
        // int cnt0 = 0, cnt1 = 0;
        // for(char c: s.toCharArray()){
        //     if(c == '0') cnt0++;
        //     else cnt1++;
        // }
        // if(cnt1 == 0 || cnt0 == 0) return 0;
        int missMatch = 0;
        // char[] sorted = Arrays.sort(s.toCharArray());
        for(int i=0; i<s.length(); i+=2){
            if(s.charAt(i) != s.charAt(i+1)) missMatch += 1;
        }
        return missMatch;
    }
}
