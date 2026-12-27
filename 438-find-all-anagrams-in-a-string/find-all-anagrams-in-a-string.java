class Solution {
    public List<Integer> findAnagrams(String s, String p) {
    int[] need = new int[26], have = new int[26];
    for (char c : p.toCharArray()) need[c - 'a']++;
    List<Integer> res = new ArrayList<>();
    for (int right = 0; right < s.length(); right++) {
        have[s.charAt(right) - 'a']++;
        if (right >= p.length())
            have[s.charAt(right - p.length()) - 'a']--;
        if (Arrays.equals(have, need))
            res.add(right - p.length() + 1);
    }
    return res;
}
}