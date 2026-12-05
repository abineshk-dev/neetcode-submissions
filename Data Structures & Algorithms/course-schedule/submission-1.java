class Solution {
    List<List<Integer>> adj;
    List<Integer> topo;
    Queue<Integer> q;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        adj=new LinkedList<>();
        topo=new LinkedList<>();
        q=new LinkedList<>();
        int[] inDegree=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            adj.add(new LinkedList<>());
        }
        for(int[] node : prerequisites){
            int u=node[0];
            int v=node[1];
            adj.get(v).add(u);
            inDegree[u]++;
        }
        for(int i=0;i<numCourses;i++){
            if(inDegree[i]==0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int p=q.poll();
            topo.add(p);
            for(int nei : adj.get(p)){
                inDegree[nei]--;
                if(inDegree[nei]==0){
                    q.offer(nei);
                }
            }
        }
        if(topo.size() != numCourses) return false;
        return true;
    }
}
