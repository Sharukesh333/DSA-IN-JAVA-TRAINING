class Solution {
    public  void dfsTrav(ArrayList<ArrayList<Integer>> adj,boolean[] visit,ArrayList<Integer> res,int start) {
        visit[start]=true;
        res.add(start);
        for(int i=0;i<adj.get(start).size();i++){
            if(!visit[adj.get(start).get(i)]){
                dfsTrav(adj,visit,res,adj.get(start).get(i));
            }
        }
        
    }
    
    
    
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        boolean[] visited=new boolean[adj.size()];
        dfsTrav(adj,visited,res,0);
        return res;
    }
}