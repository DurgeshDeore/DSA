class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        int i=0, n=words.length;
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        while(i < n) {
            int j = i, latters = 0;

            while(j<n && latters + words[j].length() + (j-i) <= maxWidth){
                latters += words[j].length();
                j++;
            }

            int gaps = (j-i-1), totalSpace = maxWidth - latters;
            StringBuilder line = new StringBuilder();

            if(j == n || gaps == 0){
                for(int k = i; k < j; k++){
                    line.append(words[k]);
                    if(k < j-1) 
                        line.append(" ");
                }
                while(line.length() < maxWidth) 
                    line.append(" ");
            }else{
                int extraSpace = totalSpace%gaps;
                StringBuilder gap = new StringBuilder();

                for(int k=0; k<(totalSpace/gaps); k++) gap.append(" ");

                for(int k=i; k < j-1; k++){
                    line.append(words[k]);
                    if(extraSpace > 0){
                        line.append(" ");
                        extraSpace -= 1;
                    }
                    line.append(gap);
                }
                line.append(words[j-1]);
            }
            
            res.add(line.toString());

            i = j;
        }

        return res;
    }
}
