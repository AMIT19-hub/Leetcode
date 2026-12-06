class Solution {
    public int minOperations(int[] nums, int x) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int target = sum - x;
        int i = 0;
        long windowSum = 0;
        int maxLen = -1;
        for (int j = 0; j < nums.length; j++) {
            windowSum += nums[j];
            while (i <= j && windowSum > target) {

                windowSum -= nums[i];
                i++;
            }
            if (windowSum == target) {
                maxLen = Math.max(maxLen, j - i + 1);
            }

        }
        return maxLen == -1 ? -1 : nums.length - maxLen;
    }
}