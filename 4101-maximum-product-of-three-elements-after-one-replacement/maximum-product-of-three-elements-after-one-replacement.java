import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        // Step 1: Find the two largest absolute values
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long value = Math.abs((long) num);

            if (value >= max1) {
                max2 = max1;
                max1 = value;
            } 
            else if (value > max2) {
                max2 = value;
            }
        }

        // Step 2: Replace one element with 100000
        long answer = max1 * max2 * 100000L;

        // Step 3: Sort the array
        Arrays.sort(nums);

        // Step 4: If n >= 4, we can keep three original elements
        if (n >= 4) {

            long product1 = (long) nums[n - 1]
                          * nums[n - 2]
                          * nums[n - 3];

            long product2 = (long) nums[0]
                          * nums[1]
                          * nums[n - 1];

            answer = Math.max(answer,
                     Math.max(product1, product2));
        }

        return answer;
    }
}