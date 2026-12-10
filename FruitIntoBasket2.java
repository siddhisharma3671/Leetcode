class Solution {
    public int totalFruit(int[] fruits) {

        int n = fruits.length;
        int left = 0;
        int right = 0;
        int maxLength = 0;

        HashMap<Integer, Integer> mpp = new HashMap<>();

        while (right < n) {

            // Add current fruit
            mpp.put(fruits[right],
                mpp.getOrDefault(fruits[right], 0) + 1);

            // If distinct fruits are more than 2
            if (mpp.size() > 2) {

                mpp.put(fruits[left],
                    mpp.get(fruits[left]) - 1);

                if (mpp.get(fruits[left]) == 0) {
                    mpp.remove(fruits[left]);
                }

                left++;
            }

            // Update maximum length
            if (mpp.size() <= 2) {
                maxLength = Math.max(
                    maxLength, right - left + 1
                );
            }

            right++;
        }

        return maxLength;
    }
}
