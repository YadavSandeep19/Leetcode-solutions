class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // Early exit if s is longer than t
        if (n > m) {
            return false;
        }
        
        // a: number of characters in s matched using 0 replacements
        // b: number of characters in s matched using at most 1 replacement
        int a = 0;
        int b = 0;
        
        for (int j = 0; j < m; j++) {
            char currentT = t.charAt(j);
            
            // Update b first so it uses the previous state of a
            if (b < n) {
                if (s.charAt(b) == currentT) {
                    b++;
                }
            }
            
            // Check if we can use currentT as a replacement for s[a]
            if (a < n) {
                b = Math.max(b, a + 1);
            }
            
            // Update a (standard subsequence matching with 0 replacements)
            if (a < n && s.charAt(a) == currentT) {
                a++;
            }
            
            // If we've matched all characters of s using at most 1 replacement
            if (b == n) {
                return true;
            }
        }
        
        return b == n;
    }
}
