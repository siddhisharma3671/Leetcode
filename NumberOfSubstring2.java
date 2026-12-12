class Solution {
    public int numberOfSubstrings(String s) {

        int lastSeen[] = {-1, -1, -1};
        int cnt = 0;

        for (int i = 0; i < s.length(); i++) {

            // Update the last seen index
            lastSeen[s.charAt(i) - 'a'] = i;

            // Check if all three characters are present
            if (lastSeen[0] != -1 &&
                lastSeen[1] != -1 &&
                lastSeen[2] != -1) {

                cnt = cnt + (1 + Math.min(
                    lastSeen[0],
                    Math.min(lastSeen[1], lastSeen[2])
                ));
            }
        }

        return cnt;
    }
}
