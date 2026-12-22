class Solution {
    public String replaceDigits(String s) {
       String ans = "";
       for(int i = 0; i < s.length(); i++){
        if(i % 2 == 0){
            ans += s.charAt(i);
        }
        else{
            ans += shift(s.charAt(i - 1), s.charAt(i));
        }
       }
       return ans; 
    }
    public char shift(char ch, int n){
        return (char)(ch + (n - '0'));
    }
}