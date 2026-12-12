
class Solution {
    public int numberOfSubstrings(String s) {

        int n = s.length();
        int count = 0;

        int[] hash = new int[3];

        for (int i = 0; i < n; i++) {

            hash = new int[3];

            for (int j = i; j < n; j++) {

                hash[s.charAt(j) - 'a']++;

                if (hash[0] + hash[1] + hash[2] == 3) {
                    count += (n - j);
                    break;
                }
            }
        }

        return count;
    }
}
