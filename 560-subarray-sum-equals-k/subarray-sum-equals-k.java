class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> m = new HashMap<>();
        int prefixSum =0;
        int count = 0;
        m.put(0,1);
        for(int num : nums){
            prefixSum += num;
            count += m.getOrDefault(prefixSum-k,0);
            m.put(prefixSum,m.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}