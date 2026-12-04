class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        int currmax = 0;
        int currmin = 0;
        int ans = nums[0];
        for(int i = 1; i < nums.length; i++){
            currmax = Math.max(nums[i], Math.max(max * nums[i], min * nums[i]));
            currmin = Math.min(nums[i], Math.min(min * nums[i], max * nums[i]));
            max = currmax;
            min = currmin;
            ans = Math.max(ans, currmax);
        }
        return ans;
    }
}