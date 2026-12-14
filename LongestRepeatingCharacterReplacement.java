
class Solution {
    public int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Increase frequency
            freq[ch - 'A']++;

            // Update maximum frequency
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // Calculate window size
            int windowSize = right - left + 1;

            // Shrink invalid window
            if (windowSize - maxFreq > k) {

                freq[s.charAt(left) - 'A']--;

                left++;
            }

            // Update maximum length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
