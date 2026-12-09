class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> li = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(int x : candies){
            if(x > max){
                max = x;
            }
        }
        for(int x : candies){
            if(x + extraCandies >= max){
                li.add(true);
            }
            else{
                li.add(false);
            }
        }
        return li;
    }
}