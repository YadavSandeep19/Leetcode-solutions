class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedily try placing a bucket to the right (i + 1)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (bucket) and i + 2 (covered by this bucket).
                    // The loop's i++ will move the pointer to i + 3.
                    i += 2;
                } 
                // 2. Otherwise, place a bucket to the left (i - 1) if empty
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
