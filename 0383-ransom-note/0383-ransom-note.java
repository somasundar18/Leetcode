class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int [] freq = new int [26];
        for(char ch : magazine.toCharArray()){
            freq[ch - 'a']++;
        }
        for(char ch : ransomNote.toCharArray()){
            int idx = ch - 'a';
            if(freq[idx] == 0){
                return false;
            }
            freq[idx]--;
        }
        return true;
    }
}