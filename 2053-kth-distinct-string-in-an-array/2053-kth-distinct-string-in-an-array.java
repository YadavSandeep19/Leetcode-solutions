import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> frequencyMap = new HashMap<>();
        
        // First pass: Count occurrences of each string
        for (String str : arr) {
            frequencyMap.merge(str, 1, Integer::sum);
        }
        
        // Second pass: Find the kth string with a frequency of 1
        for (String str : arr) {
            if (frequencyMap.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        
        return "";
    }
}
