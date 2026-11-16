class Solution {
    public String digitSum(String s, int k) {
        
        while(k<s.length()) {
             int n = s.length();
        StringBuilder t = new StringBuilder();
            for(int i = 0 ; i < n; i+=k) {
                int ans = 0;
                for(int j = i ; j <Math.min(i+k,n);++j) {
                    ans += s.charAt(j) - '0';
                }
                t.append(ans);
            }
            s = t.toString();

        }
        return s;
    }
}