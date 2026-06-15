

import java.util.*;

public class Main {

    public static void addVertices(ArrayList<ArrayList<Integer>> adjList, int V) {
        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public static void addEdges(ArrayList<ArrayList<Integer>> adjList, int u, int v) {
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    public static void printAdjList(ArrayList<ArrayList<Integer>> adjList) {
        System.out.println("\nAdjacency List:");
        for (int i = 0; i < adjList.size(); i++) {
            System.out.print(i + " --> ");
            for (int j : adjList.get(i)) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 
    public static void createAdjMatrix(int[][] adjMatrix, ArrayList<ArrayList<Integer>> adjList) {
        for (int i = 0; i < adjList.size(); i++) {
            for (int j : adjList.get(i)) {
                adjMatrix[i][j] = 1;
            }
        }
    }

    // Print adjacency matrix
    public static void printAdjMatrix(int[][] adjMatrix) {
        System.out.println("\nAdjacency Matrix:");
        for (int i = 0; i < adjMatrix.length; i++) {
            for (int j = 0; j < adjMatrix.length; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int V = 6; // number of vertices

        // Create adjacency list
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        addVertices(adjList, V);

        // Create adjacency matrix
        int[][] adjMatrix = new int[V][V];

        // Add edges
        addEdges(adjList, 0, 1);
        addEdges(adjList, 0, 2);
        addEdges(adjList, 1, 3);
        addEdges(adjList, 2, 4);
        addEdges(adjList, 4, 5);

        // Convert list to matrix
        createAdjMatrix(adjMatrix, adjList);

        printAdjList(adjList);
        // Print results
        printAdjMatrix(adjMatrix);
    }
}

