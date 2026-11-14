class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> notVis = new HashSet<>(wordList);
        if(!notVis.contains(endWord)) return 0;
        int seq = 1;
        Queue<String> q = new LinkedList<>();
        q.add(beginWord);
        notVis.remove(beginWord);
        while(!q.isEmpty()){
            int n = q.size();
            for(int i=0; i<n; i++){
                String cur = q.poll();
                if(cur.equals(endWord)) return seq;
                int m = cur.length();
                char[] curChars = cur.toCharArray();
                for(int j=0; j<m; j++){ // try every possible replacement
                    char curChar = curChars[j];
                    for(char c='a'; c<='z'; c++){
                        if(c == curChar) continue;
                        char[] temp = Arrays.copyOf(curChars, m);
                        temp[j] = c;
                        String next = new String(temp);
                        if(notVis.contains(next)){
                            q.add(next);
                            notVis.remove(next);
                        }
                    }
                    curChars[j] = curChar;
                }
            }
            seq += 1;
        }
        return 0;
    }
}
