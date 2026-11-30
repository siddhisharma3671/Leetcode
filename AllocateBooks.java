class Solution {

    // Helper function
    public int countStudents(int[] arr, int pages) {

        int students = 1;
        long pagesStudent = 0;

        for (int i = 0; i < arr.length; i++) {

            if (pagesStudent + arr[i] <= pages) {
                pagesStudent += arr[i];
            }
            else {
                students++;
                pagesStudent = arr[i];
            }
        }

        return students;
    }

    // Main function
    public int findPages(int[] arr, int m) {

        int n = arr.length;

        // Edge case
        if (m > n) {
            return -1;
        }

        int low = 0;
        int high = 0;

        // Find low and high
        for (int i = 0; i < n; i++) {
            low = Math.max(low, arr[i]);
            high += arr[i];
        }

        int ans = -1;

        // Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            int students = countStudents(arr, mid);

            if (students <= m) {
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
