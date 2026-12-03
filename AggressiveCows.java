
import java.util.Arrays;

class Solution {

    // Helper function
    public boolean canPlace(int[] arr, int cows, int dist) {

        int count = 1;
        int lastCow = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] - lastCow >= dist) {
                count++;
                lastCow = arr[i];
            }

            if (count >= cows) {
                return true;
            }
        }

        return false;
    }

    // Main function
    public int aggressiveCows(int[] arr, int k) {

        Arrays.sort(arr);

        int n = arr.length;

        int low = 1;
        int high = arr[n - 1] - arr[0];

        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canPlace(arr, k, mid)) {

                ans = mid;
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return ans;
    }
}
