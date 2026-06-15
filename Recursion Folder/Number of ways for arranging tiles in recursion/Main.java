// User function Template for Java

class Solution {
    static long arrangeTiles(int N) {
        // code here
        if(N<=3){
            return 1;
        }
        return arrangeTiles(N-1)+arrangeTiles(N-4);
    }
}