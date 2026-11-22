class Solution {
    public boolean checkString(String s) {
        int totalA = 0, curA = 0;
        for(char c: s.toCharArray()) totalA =(c=='a')? totalA+1: totalA;
        for(char c: s.toCharArray()) {
            curA =(c=='a')? curA+1: curA;
            if(c == 'b' && curA < totalA) return false;
        }
        return true;
    }
}
