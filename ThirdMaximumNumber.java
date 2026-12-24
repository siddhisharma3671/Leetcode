
class Solution {
    public int thirdMax(int[] nums) {

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int num : nums) {

            // Skip duplicate numbers
            if (num == first || num == second || num == third) {
                continue;
            }

            // Largest number
            if (num > first) {
                third = second;
                second = first;
                first = num;
            }

            // Second largest number
            else if (num > second) {
                third = second;
                second = num;
            }

            // Third largest number
            else if (num > third) {
                third = num;
            }
        }

        // If third maximum doesn't exist
        if (third == Long.MIN_VALUE) {
            return (int) first;
        }

        return (int) third;
    }
}
