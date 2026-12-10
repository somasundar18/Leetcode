class Solution {
    public int titleToNumber(String columnTitle) {
        int [] arr = new int [columnTitle.length()];
        for(int i = 0; i < columnTitle.length(); i++){
            arr[i] = columnTitle.charAt(i) - 'A' + 1;
        }
        int ans = 0;
        int multiplier = 1;
        for(int i = columnTitle.length() - 1; i >= 0; i--){
            ans += arr[i] * multiplier;
            multiplier *= 26;
        }
        return ans;
    }
}