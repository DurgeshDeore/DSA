class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length, len = 0;
        int[] lis = new int[n];
        int[] lds = new int[n];

        lis[0] = 1; lds[n-1] = 1;

        for(int i=1; i<n; i++) lis[i] = (arr[i-1] < arr[i])? lis[i-1]+1: 1;
        for(int i=n-2; i>=0; i--) lds[i] = (arr[i+1] < arr[i])? lds[i+1]+1: 1;

        for(int i=0; i<n; i++) {
            if(lis[i] >= 2 && lds[i] >= 2){
                len = Math.max(len, lis[i]+lds[i]-1);
            }
        }

        return len;
    }
}
