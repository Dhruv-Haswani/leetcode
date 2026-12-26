class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0,sum=0,minLength=Integer.MAX_VALUE;
        for(int r = 0 ; r < nums.length;r++){
            sum += nums[r];
            while(sum >=target){
                minLength = Math.min(minLength,r-l+1);
                sum -= nums[l];
                l++;
                
            }
        }
            return minLength == Integer.MAX_VALUE ? 0 : minLength;
        
        
    }
}