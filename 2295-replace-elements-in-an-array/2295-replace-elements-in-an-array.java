
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Step 2: Perform operations
        for (int i = 0; i < operations.length; i++) {

            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            // Find index of oldValue
            int index = map.get(oldValue);

            // Update array
            nums[index] = newValue;

            // Update HashMap
            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}
