import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Store each number and its current index for O(1) lookup
        Map<Integer, Integer> valueToIndex = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }

        // Apply each replacement operation in order
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            // Retrieve the index of the old value and update the array
            int index = valueToIndex.get(oldVal);
            nums[index] = newVal;

            // Update the map with the new value's position
            valueToIndex.remove(oldVal);
            valueToIndex.put(newVal, index);
        }

        return nums;
    }
}
