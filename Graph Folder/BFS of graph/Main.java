/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/

import java.util.*;

class Main {
    public static void addVertices( ArrayList<ArrayList<int[]>> adjList, int v){
        for(int i = 0;i<v;i++){
            adjList.add(new ArrayList<int[]>());
        }
    }
    public static void addEdges( ArrayList<ArrayList<int[]>> adjList, int v, int u, int w){
        adjList.get(v).add(new int[]{u,w});
        adjList.get(u).add(new int[]{v,w});
    }
    public static void printAdjList( ArrayList<ArrayList<int[]>> adjList){
        for(int i = 0;i<adjList.size();i++){
            System.out.print(i + " --> "); // parent node
            for(int j = 0;j<adjList.get(i).size();j++){
                System.out.print("["+adjList.get(i).get(j)[0] + ",  "+ adjList.get(i).get(j)[1]+" ]" +"  ");
            }
            System.out.println();
        }
    }
    public static void createAdjMatrix(int[][] adjMatrix, ArrayList<ArrayList<int[]>> adjList){
        for(int i = 0;i<adjList.size();i++){
            for(int j = 0;j<adjList.get(i).size();j++){
                //(i, adjList.get(0).get(0)) , (i, adjList.get(1).get(1)) // edges
                adjMatrix[i][adjList.get(i).get(j)[0]] = adjList.get(i).get(j)[1];
                adjMatrix[adjList.get(i).get(j)[0]][i] = adjList.get(i).get(j)[1];
            }
        }
    }
    public static void printAdjMatrix(int[][] adjMatrix){
        int n = adjMatrix.length;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                System.out.print(adjMatrix[i][j]+ "  ");
            }
            System.out.println();
        }
    }
    public static void bfs (ArrayList<ArrayList<int[]>> adjList,boolean[] visited,int start){
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        visited[start]=true;
        while(!q.isEmpty()){
            int temp=q.poll();
            System.out.print(temp+" ");
            for(int i=0;i<adjList.get(temp).size();i++){
                int child=adjList.get(temp).get(i)[0];
                if(!visited[child]){
                    q.add(child);
                    visited[child]=true;
                }
            }
        }
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<int[]>> adjList = new ArrayList<>();
        addVertices(adjList, 9);
        int[][] adjMatrix = new int[9][9];
        for(int i = 0;i<9;i++){
            Arrays.fill(adjMatrix[i],0);
        }
        
        addEdges(adjList, 0, 1, 3);
        addEdges(adjList, 0, 3, 2);
        addEdges(adjList, 0, 8, 4);
        addEdges(adjList, 1, 7, 4);
        addEdges(adjList, 2, 3, 6);
        addEdges(adjList, 2, 7, 2);
        addEdges(adjList, 2, 5, 1);
        addEdges(adjList, 3, 4, 1);
        addEdges(adjList, 4, 8, 8);
        addEdges(adjList, 5, 6, 8);
        createAdjMatrix(adjMatrix, adjList);
        printAdjList(adjList);
        System.out.println();
        printAdjMatrix(adjMatrix);
        System.out.println();
        boolean[] visited = new boolean[9];
        bfs(adjList, visited, 0);

    }
}




class Solution {
    public void bfsTraversal(ArrayList<ArrayList<Integer>> adj,boolean[] vist,ArrayList<Integer> res){
        Queue<Integer> q=new LinkedList<>();
        q.add(0);
        vist[0]=true;
        // res.add(0);
        while(!q.isEmpty()){
            int temp =q.poll();
            res.add(temp);
            
            for(int i=0;i<adj.get(temp).size();i++){
                int child= adj.get(temp).get(i);
                if(!vist[child]){
                    q.add(child);
                    vist[child]=true;
                }
            }
        }
    }
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
     ArrayList<Integer> ar= new ArrayList<>();
     boolean[] Visited = new boolean[adj.size()];
     bfsTraversal(adj,Visited,ar);
     return ar;
    }
}