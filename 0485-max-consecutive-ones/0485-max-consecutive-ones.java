class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int Max = 0;
        int max = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 1){
                max++;
                Max = Math.max(Max, max);
            }
            else{
                max = 0;
            }
        }
        return Max;
    }
}