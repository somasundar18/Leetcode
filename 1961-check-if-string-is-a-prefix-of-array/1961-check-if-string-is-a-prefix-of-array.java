class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans = "";
        for(String ch : words){
            ans += ch;
            if(s.equals(ans)){
                return true;
            }
        }
        return false;
    }
}