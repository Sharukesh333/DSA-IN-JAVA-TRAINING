/*
class Node {
    int data;
    Node left, right;

    public Node(int d)
    {
        data = d;
        left = right = null;
    }
}
*/

class Solution {
    public static int n,ans;
    public void edit(Node root , int k){
        if(root ==null){
            return ;
        }
        edit(root.left ,k);
        n++;
        if(n==k){
            ans = root.data;
            return;
        }
        edit(root.right , k) ;
        
        
    }
    public int kthSmallest(Node root, int k) {
        // code here
        n=0;
        ans = -1;
        edit(root , k);
        return ans;
    }
}