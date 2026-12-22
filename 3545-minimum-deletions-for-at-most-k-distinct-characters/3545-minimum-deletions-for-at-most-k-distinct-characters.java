class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int [26];
        for(char ch : s.toCharArray()){
            int idx = ch - 'a';
            freq[idx]++;
        }
        Arrays.sort(freq);
        int distinct = 0;
        for(int i : freq){
            if(i > 0){
                distinct++;
            }
        }
        int ans = 0;
        if(distinct > k){
            for(int i = 0; i < freq.length; i++){
                if(freq[i] > 0){
                    ans += freq[i];
                    freq[i] = 0;
                    distinct--;
                }
                if(distinct == k){
                    break;
                }
            }
        }
        return ans;
    }
}