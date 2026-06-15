class Solution {
    public int[] dijkstra(int V, int[][] edges, int src) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][0]).add(new int[]{edges[i][1], edges[i][2]});
            adj.get(edges[i][1]).add(new int[]{edges[i][0], edges[i][2]});
        }
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq.add(new int[]{0,src});
        while(!pq.isEmpty()){
            int distTillNow = pq.peek()[0];
            int node = pq.poll()[1];
            for(int i=0;i<adj.get(node).size();i++){
                int child = adj.get(node).get(i)[0];
                int edgeWeight = adj.get(node).get(i)[1];
                int sourceToChildDist = edgeWeight + distTillNow;
                if(dist[child] > sourceToChildDist){
                    dist[child] = sourceToChildDist;
                    pq.add(new int[]{sourceToChildDist, child});
                }
            }
        }
        return dist;
    }
}

