import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int maxMask = 1 << n;
        
        // need[i] stores a bitmask of all prerequisites that must come before node i
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] |= (1 << u);
        }

        // dp[mask] = max profit achievable using the subset of nodes in mask
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < maxMask; mask++) {
            // Skip unreachable states
            if (dp[mask] == -1) continue;

            // The 1-based position of the next node to be placed
            int pos = Integer.bitCount(mask) + 1;

            // Try placing every unvisited node i
            for (int i = 0; i < n; i++) {
                // If node i is already in the mask, skip it
                if ((mask & (1 << i)) != 0) continue;

                // Check if all prerequisites for node i are already in the mask
                if ((mask & need[i]) == need[i]) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[i] * pos);
                }
            }
        }

        return dp[maxMask - 1];
    }
}
