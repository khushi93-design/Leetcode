
class Solution {
    public long maxProduct(int[] nums) {

        long first = 0;
        long second = 0;

        for (int i = 0; i < nums.length; i++) {

            long value = Math.abs((long) nums[i]);

            if (value > first) {
                second = first;
                first = value;
            }
            else if (value > second) {
                second = value;
            }
        }

        return first * second * 100000;
    }
}
