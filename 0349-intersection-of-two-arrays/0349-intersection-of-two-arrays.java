class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Map<Integer, Integer> mp = new HashMap<>();
        List<Integer> li = new ArrayList<>();
        for(int x : nums1){
            mp.put(x, mp.getOrDefault(x, 0) + 1);
        }
        for(int x : nums2){
            if(mp.containsKey(x)){
                li.add(x);
                mp.remove(x);
            }
        }
        return li.stream().mapToInt(Integer::intValue).toArray();
    }
}