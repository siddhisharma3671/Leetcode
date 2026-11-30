
class Solution {

    // Helper function
    public int countSubarrays(int[] nums, int sumLimit) {

        int subarrays = 1;
        long currentSum = 0;

        for (int i = 0; i < nums.length; i++) {

            if (currentSum + nums[i] <= sumLimit) {
                currentSum += nums[i];
            }
            else {
                subarrays++;
                currentSum = nums[i];
            }
        }

        return subarrays;
    }

    // Main function
    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        // Calculate low and high
        for (int i = 0; i < nums.length; i++) {

            low = Math.max(low, nums[i]);
            high += nums[i];
        }

        int ans = -1;

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            int subarrays = countSubarrays(nums, mid);

            if (subarrays <= k) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
