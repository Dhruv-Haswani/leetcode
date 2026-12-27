class Solution {
    public int totalFruit(int[] fruits) {
        int l = 0;
        int maxL = 0;
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int r = 0 ; r < fruits.length;r++){
            m.put(fruits[r], m.getOrDefault(fruits[r],0)+1);
            while(m.size()>2){
                m.put(fruits[l],m.get(fruits[l])-1);
                if(m.get(fruits[l])==0){
                    m.remove(fruits[l]);
                }
                l++;
            }
            maxL=Math.max(maxL,r-l+1);

        }
        return maxL;
        
    }
}