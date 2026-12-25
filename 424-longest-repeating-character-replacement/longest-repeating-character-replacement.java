class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int best = 0;
        int[] count = new int[26];
        int maxC = 0;

        for (int r = 0; r < s.length(); r++) {

            count[s.charAt(r) - 'A']++;

            maxC = Math.max(maxC, count[s.charAt(r) - 'A']);

            while ((r - l + 1) - maxC > k) {
                count[s.charAt(l) - 'A']--;
                l++;
            }

            best = Math.max(best, r - l + 1);
        }

        return best;
    }
}