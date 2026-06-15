class Solution {
    public void dfs(ArrayList<String> answer, int[] start, int[][] maze, boolean[][] vist, String temp){
        int i = start[0];
        int j = start[1];
        int n = maze.length;
        if(i == n-1 && j == n-1){
            answer.add(temp);
            vist[i][j] = false;
            return;
        }
        vist[i][j] = true;
        if(i+1<n && i+1>=0 && j>=0 && j<n && maze[i+1][j] == 1 && !vist[i+1][j]){
            dfs(answer, new int[]{i+1,j},maze,vist,temp + "D");
        }if(i<n && i>=0 && j-1>=0 && j-1<n && maze[i][j-1] == 1 && !vist[i][j-1]){
            dfs(answer, new int[]{i,j-1},maze,vist,temp + "L");
        }if(i<n && i>=0 && j+1>=0 && j+1<n && maze[i][j+1] == 1 && !vist[i][j+1]){
            dfs(answer, new int[]{i,j+1},maze,vist,temp + "R");
        }if(i-1<n && i-1>=0 && j>=0 && j<n && maze[i-1][j] == 1 && !vist[i-1][j]){
            dfs(answer, new int[]{i-1,j},maze,vist,temp + "U");
        }
        vist[i][j] = false;
    }
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        ArrayList<String> answer = new ArrayList<>();
        int n = maze.length;
        boolean[][] vist = new boolean[n][n];
        dfs(answer,new int[]{0,0},maze,vist, "");
        return answer;
    }
}