class Solution {
    // public int backrtrack(int[] arr)
    public int minRange(int a, int b, int c) {
        int minDiff = Math.max(a,  Math.max(b, c)) - Math.min(a,  Math.min(b, c));
        if(minDiff == 0) return 0;
        int[] arr = new int[]{a, b, c};
        Arrays.sort(arr);
        // arr[2] = arr[0]+arr[1]; 
        return Math.min(arr[2] - arr[0], arr[1]);
    }
}
