class Solution {
    int moves=0;
    public int towerOfHanoi(int n, int from, int to, int aux) {
        // code here
        if(n==0){
            return -1;
        }
        towerOfHanoi(n-1,from,aux,to);
        moves++;
        towerOfHanoi(n-1,aux,to,from);
        return moves;
    }
}
