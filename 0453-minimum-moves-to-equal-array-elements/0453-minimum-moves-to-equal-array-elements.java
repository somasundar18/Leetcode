class Solution {
    public int minMoves(int[] nums) {
        int min = Integer.MAX_VALUE;
        for(int a : nums){
            if(min > a){
                min = a;
            }
        }
        int ans = 0;
        for(int a : nums){
            if(a == min){
                continue;
            }
            else{
                ans += a - min;
            }
        }
        return ans;
    }
}