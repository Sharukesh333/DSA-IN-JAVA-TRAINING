/*
class Node {
    int data;
    Node left, right;

    Node(int d)
    {
        data = d;
        left = right = null;
    }
}
*/

class Solution {
    public int height(Node root){
        if(root==null){
            return 0;
        }
        int leftHeight=height(root.left);
        int rightHeight=height(root.right);
        if(leftHeight==-1 || rightHeight==-1){
            return -1;
        }
        if(Math.abs(leftHeight - rightHeight) > 1 ){
            return -1;
        }
        return 1+Math.max(leftHeight,rightHeight);
    }
    public boolean isBalanced(Node root) {
        // code here
        if(height(root)==-1){
            return false;
        }
        else{
            return true;
        }
    }
}

//Method 2

class Solution {
    
    public int height(Node root){
        if(root == null){
            return 0;
        }
        
        return 1+ Math.max(height(root.left),height(root.right));
    }
    
    
    
    
    public boolean isBalanced(Node root) {
        // code here
        if(root == null){
            return true;                    
        }
        
        if(Math.abs(height(root.left) - height(root.right))>1){
            return false;
        }
        
        return isBalanced(root.left) && isBalanced(root.right);
        
        
    }
}