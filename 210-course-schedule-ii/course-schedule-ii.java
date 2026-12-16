class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] g = new ArrayList[numCourses];
        for(int i = 0; i <numCourses;i++){
            g[i] = new ArrayList<>();
        }
        int[] indegree = new int[numCourses];
        for(int[] pair : prerequisites){
            int a = pair[0];
            int b = pair[1];
            g[b].add(a);
            indegree[a]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0 ; i < numCourses ; i++){
            if(indegree[i] ==0){
                q.offer(i);
            }
        }
        int[] res = new  int[numCourses];
        int ind = 0;
        while(!q.isEmpty()) {
            int node = q.poll();
            res[ind++] = node;
            for(int neighbour : g[node]){
                indegree[neighbour]--;
                if(indegree[neighbour]==0){
                    q.offer(neighbour);
                }
            }
        }if(ind == numCourses){
            return res;
        }
        return new int[0];

    }
}