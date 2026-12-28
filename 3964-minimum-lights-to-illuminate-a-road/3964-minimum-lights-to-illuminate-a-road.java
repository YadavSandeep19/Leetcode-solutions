class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        // 1. Mark illuminated ranges using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        // 2. Compute prefix sum and count needed bulbs for unlit gaps
        int activeLights = 0;
        int unlitStreak = 0;
        int additionalBulbs = 0;

        for (int d : diff) {
            activeLights += d;
            if (activeLights == 0) {
                unlitStreak++;
            } else {
                // Each new bulb covers up to 3 positions (j-1, j, j+1)
                additionalBulbs += (unlitStreak + 2) / 3;
                unlitStreak = 0;
            }
        }

        // Account for any trailing unlit segment at the end of the road
        additionalBulbs += (unlitStreak + 2) / 3;

        return additionalBulbs;
    }
}
