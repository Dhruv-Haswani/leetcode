class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> s = new HashSet<>();
        for(int num : nums){
            s.add(num);
        }
        int maxL = 0;
        for(int num : s){
            if(!s.contains(num-1)){
                int curr = num;
                int l=1;
                while(s.contains(curr+1)){
                    curr++;
                    l++;
                }
                maxL = Math.max(maxL,l);
            }
        }
        return maxL;
        
    }
}