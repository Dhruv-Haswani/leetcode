class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] l = new int[26];
        List<Integer> res  = new ArrayList<>(); 
        int s1=0;
        int e = 0;  
        for(int i = 0;i<s.length();i++){
            l[s.charAt(i)-'a']=i;
            
        }
        for(int i = 0 ; i < s.length() ;i++){
            e = Math.max(e,l[s.charAt(i)-'a']);
            if(i==e){
                res.add(e-s1+1);
                s1=i+1;
            }
        }
        return res;
        

        
    }
}