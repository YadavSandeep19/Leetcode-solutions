class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long minDiff = Long.MAX_VALUE;
        
        // Calculate total sum using long to avoid integer overflow
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        long prefixSum = 0;
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            
            // Calculate floor-rounded averages
            long prefixAvg = prefixSum / (i + 1);
            // Guard against division by zero on the last index
            long suffixAvg = (i == n - 1) ? 0 : suffixSum / (n - i - 1);
            
            long diff = Math.abs(prefixAvg - suffixAvg);
            
            // Strictly less than (<) ensures we keep the smallest index on ties
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        
        return ans;
    }
}
