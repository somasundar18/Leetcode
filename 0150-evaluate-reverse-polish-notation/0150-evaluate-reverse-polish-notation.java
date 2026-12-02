class Solution {
    public int evalRPN(String[] tokens) {
       Stack <Integer> st = new Stack<>();
       int ans = 0;
       for(int i = 0; i < tokens.length; i++){
        String ch = tokens[i];
        if(!ch.equals("+") && !ch.equals("-") && !ch.equals("*") && 
        !ch.equals("/")){
            st.push(Integer.parseInt(tokens[i]));
        }
        else{
            int b = st.pop();
            int a = st.pop();
            if(ch.equals("+")) ans = a + b;
            else if(ch.equals("-")) ans = a - b;
            else if(ch.equals("*")) ans = a * b;
            else ans = a / b;
            st.push(ans);
        }
       }
       return st.pop(); 
    }
}