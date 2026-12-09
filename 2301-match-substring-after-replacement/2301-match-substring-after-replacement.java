class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII table covers all uppercase, lowercase letters, and digits (0-127)
        boolean[][] canReplace = new boolean[128][128];
        
        // Populate allowed directional replacements: oldChar -> newChar
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Slide 'sub' across every valid starting position in 's'
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                // If characters don't match directly and no valid mapping exists
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}
