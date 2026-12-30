class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int maxR = nums[0];
        for(int i=1;i<n;i++){
            if(i>maxR){
                return false;
            }
            maxR = Math.max(maxR,i+nums[i]);
            if(maxR>=n-1){
                return true;
            }
        }
        return true;
    }
}