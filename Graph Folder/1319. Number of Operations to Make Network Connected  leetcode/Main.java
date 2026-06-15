class Solution {
    public void dfs(ArrayList<ArrayList<Integer>> adj, boolean[] visit , int start){
        visit[start] = true;
        
        for(int i=0 ; i< adj.get(start).size() ; i++){
            if(!visit[adj.get(start).get(i)])
                dfs(adj , visit , adj.get(start).get(i));
        }
    }
    public int makeConnected(int v, int[][] edges) {
        int totedges = edges.length;
        boolean visit[] = new boolean[v];
        Arrays.fill(visit , false);
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<v ; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0 ; i< edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        int comp= 0;
        for(int i =0 ; i<v ; i++){
            if(visit[i] == false){
                
                dfs(adj , visit ,i);
                comp++;
            }
        }
        int ext = totedges - v+1;
        //System.out.print();
        if(totedges < v-1){
            return -1;
        }
        return comp-1;
        
    }
}