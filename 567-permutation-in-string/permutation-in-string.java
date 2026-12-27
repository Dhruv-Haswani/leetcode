import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if(n > m){
            return false;
        }

        int[] f1 = new int[26];
        int[] f2 = new int[26];

        for(char c : s1.toCharArray()){
            f1[c-'a']++;
        }

        for(int r = 0; r < m; r++){

            f2[s2.charAt(r)-'a']++;

            if(r >= n){
                f2[s2.charAt(r-n)-'a']--;
            }

            if(r >= n-1){
                if(Arrays.equals(f1,f2)){
                    return true;
                }
            }
        }

        return false;
    }
}
