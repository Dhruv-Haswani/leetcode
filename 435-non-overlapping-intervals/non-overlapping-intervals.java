class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int endT = intervals[0][1];
        int removals = 0;
        for(int i= 1; i <intervals.length;i++){
            if(endT>intervals[i][0]){
                removals++;
            } else {
                endT = intervals[i][1];
            }
        }
        return removals;
        
    }
}