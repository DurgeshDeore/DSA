class Solution {
    public int calculate(String s) {
        int num = 0, res = 0;
        char recent = '+';
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                num *= 10;
                num += (int)(c-'0');
            } 
            if((!Character.isDigit(c) && c != ' ') || i == s.length()-1) {
                if(recent == '+'){
                    st.push(num);
                }else if(recent == '-'){
                    st.push(-num);
                }else if(recent == '*'){
                    st.push(st.pop() * num);
                }else if(recent == '/'){
                    st.push(st.pop() / num);
                }
                recent = c;
                num = 0;
            }
        }
        while(!st.isEmpty()) res += st.pop();
        return res;
    }
}
