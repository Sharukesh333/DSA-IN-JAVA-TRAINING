// User function Template for Java

class Solution {
    public int[] bellmanFord(int V, int[][] edges, int src) {
        // code here
        int[] dist=new int[V];
        Arrays.fill(dist,100000000);
        dist[src]=0;
        for(int j=1;j<=V;j++){
            for(int i=0;i<edges.length;i++){
                int v=edges[i][0];
                int u=edges[i][1];
                int wt=edges[i][2];
                if(dist[v]!=100000000 && dist[v]+wt<dist[u]){
                    if(j==V){
                        return new int[]{-1};
                    }
                    dist[u]=dist[v]+wt;
                }
            }
            
        }
        return dist;
    }
}
//To find short dis in graph