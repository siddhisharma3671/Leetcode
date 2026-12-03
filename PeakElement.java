
class Solution {
    public int findPeakElement(int[] arr) {

        int n = arr.length;

        // Edge cases
        if (n == 1) return 0;

        if (arr[0] > arr[1]) return 0;

        if (arr[n - 1] > arr[n - 2]) return n - 1;

        int low = 1;
        int high = n - 2;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Check peak element
            if (arr[mid] > arr[mid - 1] &&
                arr[mid] > arr[mid + 1]) {

                return mid;
            }

            // Increasing side: move right
            else if (arr[mid] > arr[mid - 1]) {
                low = mid + 1;
            }

            // Decreasing side: move left
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
