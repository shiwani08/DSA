class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int maj = n / 2, count = 0; 
        int ans = -1;

        if (n == 1)
        return nums[0];

        Arrays.sort(nums);

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                count++;
                if (count + 1 > maj) {
                    ans = nums[i];
                }
            }
            else {
                    count = 0;
                }
        }

        return ans;
    }
}