class Solution {
    public int n;
    public List<List<String>> res;

    public boolean isPal(String s){
        int l=0, r=s.length()-1;
        while(l<=r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public void fun(String s, List<String> cur, int i){
        if(i == n){
            res.add(new ArrayList<>(cur));
            // cur.clear();
            return;
        }
        for(int j=i+1; j<=n; j++){
            if(isPal(s.substring(i, j))){
                cur.add(s.substring(i, j));
                fun(s, cur, j);
                cur.remove(cur.size()-1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        n = s.length();
        res = new ArrayList<>();
        fun(s, new ArrayList<>(), 0);
        return res;
    }
}
