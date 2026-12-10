class Solution {
    public int titleToNumber(String columnTitle) {
        int ans = 0;
        int multiplier = 1;
        for(int i = columnTitle.length() - 1; i >= 0; i--){
            ans += (columnTitle.charAt(i) - 'A' + 1) * multiplier;
            multiplier *= 26;
        }
        return ans;
    }
}