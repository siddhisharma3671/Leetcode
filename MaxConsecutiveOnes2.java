class Solution {
    public int longestOnes(int[] nums, int k) {

        int left = 0;
        int right = 0;
        int zeroes = 0;
        int maxLength = 0;

        while (right < nums.length) {

            // Step 1: Expand the window
            if (nums[right] == 0) {
                zeroes++;
            }

            // Step 2: Shrink the window if zeroes > k
            if (zeroes > k) {

                if (nums[left] == 0) {
                    zeroes--;
                }

                left++;
            }

            // Step 3: Update maximum length
            if (zeroes <= k) {
                int length = right - left + 1;
                maxLength = Math.max(maxLength, length);
            }

            // Step 4: Move right pointer
            right++;
        }

        return maxLength;
    }
}
