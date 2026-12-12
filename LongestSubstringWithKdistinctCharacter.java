
import java.util.*;

class Solution {
    public int longestKSubstr(String s, int k) {

        int maxLength = 0;
        int l = 0, r = 0;

        HashMap<Character, Integer> mpp = new HashMap<>();

        while (r < s.length()) {

            // Add current character
            mpp.put(s.charAt(r),
                    mpp.getOrDefault(s.charAt(r), 0) + 1);

            // Shrink window if distinct characters > K
            while (mpp.size() > k) {

                char ch = s.charAt(l);

                mpp.put(ch, mpp.get(ch) - 1);

                if (mpp.get(ch) == 0) {
                    mpp.remove(ch);
                }

                l++;
            }

            // Update maximum length
            if (mpp.size() <= k) {
                maxLength = Math.max(maxLength, r - l + 1);
            }

            r++;
        }

        return maxLength;
    }
}
