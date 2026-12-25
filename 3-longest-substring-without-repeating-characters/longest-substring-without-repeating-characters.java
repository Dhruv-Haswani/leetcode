class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> m = new HashMap<>();
        int l =0;
        int maxL = 0;
        for(int r = 0;r<s.length();r++){
            char ch = s.charAt(r);
            if(m.containsKey(ch)) {
                l = Math.max(l,m.get(ch)+1);
            }
            m.put(ch,r);
            maxL = Math.max(maxL,r-l+1);
        }
        return maxL;
        
    }
}