class Solution {
    public boolean cycle(ArrayList<ArrayList<Integer>> adj , boolean[] visit , boolean[] visitOD , int s){
        visit[s] = true;
        visitOD[s] = true;
        for(int i=0 ; i<adj.get(s).size();i++){
            int child = adj.get(s).get(i);
            if(!visit[child]){
                if(cycle(adj , visit , visitOD,child)){
                    // sub graph contains cycle
                    return true;
                }
            }else if(visitOD[child]){ // contains cycle
                return true;
            }
        }
        visitOD[s] = false; // no cycle present
        return false; // no cycle present
    }
    public boolean isCyclic(int v, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<v ; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0 ; i< edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
        }
        boolean[] visit = new boolean[v];
        boolean[] visitOD = new boolean[v];
        for(int i=0; i<v ; i++){
            if(cycle(adj , visit , visitOD , i)){
                return true;
            }
        }
        return false;
        
    }
}