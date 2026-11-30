
class Solution {

    // Helper function
    public int countPainters(int[] arr, int time) {

        int painters = 1;
        long boardTime = 0;

        for (int i = 0; i < arr.length; i++) {

            if (boardTime + arr[i] <= time) {
                boardTime += arr[i];
            }
            else {
                painters++;
                boardTime = arr[i];
            }
        }

        return painters;
    }

    // Main function
    public int minTime(int[] arr, int k) {

        int n = arr.length;

        // Edge case
        if (k > n) {
            return -1;
        }

        int low = 0;
        int high = 0;

        // Calculate low and high
        for (int i = 0; i < n; i++) {

            low = Math.max(low, arr[i]);
            high += arr[i];
        }

        int ans = -1;

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            int painters = countPainters(arr, mid);

            if (painters <= k) {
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
