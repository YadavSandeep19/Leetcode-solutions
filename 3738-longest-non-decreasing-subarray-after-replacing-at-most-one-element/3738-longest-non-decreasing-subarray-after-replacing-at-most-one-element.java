class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // left[i]: length of longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        // right[i]: length of longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        // Base case: replace either the first or last element to extend by 1
        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        // Try replacing each middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                // Replacing nums[i] bridges the left and right subarrays
                ans = Math.max(ans, left[i - 1] + right[i + 1] + 1);
            } else {
                // Can only extend either the left subarray or the right subarray
                ans = Math.max(ans, Math.max(left[i - 1], right[i + 1]) + 1);
            }
        }

        return ans;
    }
}
