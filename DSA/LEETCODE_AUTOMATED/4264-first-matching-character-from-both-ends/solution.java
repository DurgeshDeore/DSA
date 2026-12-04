class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int i=0, j=n-1;
        while(i<=j){
            char c1= s.charAt(i);
            char c2= s.charAt(j);
            if(c1 == c2) return i;
            i++;
            j--;
        }
        return -1;
    }
}
