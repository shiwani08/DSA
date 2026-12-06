class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = (nums.length) / 2;
        int ans = - 1; 

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
            if(map.get(i) > count) {
                return i;
            }
        }

        return ans;
    }
}