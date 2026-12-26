class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=0;
        double sum = 0;
        for(int i = 0 ; i < k ; i++){
            sum += nums[i];
        }
        double maxSum =sum;
        for(int r = k ; r < nums.length; r++){
            sum += nums[r]-nums[r-k];
            
            maxSum = Math.max(maxSum,sum);

        }
    
    return maxSum/k;
}
}