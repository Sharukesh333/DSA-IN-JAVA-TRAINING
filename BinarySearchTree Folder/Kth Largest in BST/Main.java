/*
class Node
{
    int data;
    Node left;
    Node right;
    Node(int data)
    {
        this.data = data;
        left=null;
        right=null;
    }
}
*/
class Solution {
    // return the Kth largest element in the given BST rooted at 'root'
    public static int n,ans;
    public void edit(Node root , int k){
        if(root ==null){
            return ;
        }
        edit(root.right ,k);
        n++;
        if(n==k){
            ans = root.data;
            return;
        }
        edit(root.left, k) ;
        
        
    }
    public int kthLargest(Node root, int k) {
        // Your code here
         n=0;
        ans = -1;
        edit(root , k);
        return ans;
        
    }
}

